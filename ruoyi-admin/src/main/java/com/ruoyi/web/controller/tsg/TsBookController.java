package com.ruoyi.web.controller.tsg;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.tsg.domain.TsBook;
import com.tsg.service.ITsBookService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 书籍管理Controller
 * 
 * @author xjh
 * @date 2026-04-08
 */
@RestController
@RequestMapping("/tgs/book")
public class TsBookController extends BaseController
{
    @Autowired
    private ITsBookService tsBookService;

    /**
     * 查询书籍管理列表
     */
    @PreAuthorize("@ss.hasPermi('tgs:book:list')")
    @GetMapping("/list")
    public TableDataInfo list(TsBook tsBook)
    {
        startPage();
        List<TsBook> list = tsBookService.selectTsBookList(tsBook);
        return getDataTable(list);
    }

    /**
     * 导出书籍管理列表
     */
    @PreAuthorize("@ss.hasPermi('tgs:book:export')")
    @Log(title = "书籍管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TsBook tsBook)
    {
        List<TsBook> list = tsBookService.selectTsBookList(tsBook);
        ExcelUtil<TsBook> util = new ExcelUtil<TsBook>(TsBook.class);
        util.exportExcel(response, list, "书籍管理数据");
    }

    /**
     * 获取书籍管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('tgs:book:query')")
    @GetMapping(value = "/{bianhao}")
    public AjaxResult getInfo(@PathVariable("bianhao") Long bianhao)
    {
        return success(tsBookService.selectTsBookByBianhao(bianhao));
    }

    /**
     * 新增书籍管理
     */
    @PreAuthorize("@ss.hasPermi('tgs:book:add')")
    @Log(title = "书籍管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TsBook tsBook)
    {
        return toAjax(tsBookService.insertTsBook(tsBook));
    }

    /**
     * 修改书籍管理
     */
    @PreAuthorize("@ss.hasPermi('tgs:book:edit')")
    @Log(title = "书籍管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TsBook tsBook)
    {
        return toAjax(tsBookService.updateTsBook(tsBook));
    }

    /**
     * 删除书籍管理
     */
    @PreAuthorize("@ss.hasPermi('tgs:book:remove')")
    @Log(title = "书籍管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{bianhaos}")
    public AjaxResult remove(@PathVariable Long[] bianhaos)
    {
        return toAjax(tsBookService.deleteTsBookByBianhaos(bianhaos));
    }
}
