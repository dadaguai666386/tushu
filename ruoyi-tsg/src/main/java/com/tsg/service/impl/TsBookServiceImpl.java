package com.tsg.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tsg.mapper.TsBookMapper;
import com.tsg.domain.TsBook;
import com.tsg.service.ITsBookService;

/**
 * 书籍管理Service业务层处理
 * 
 * @author xjh
 * @date 2026-04-08
 */
@Service
public class TsBookServiceImpl implements ITsBookService 
{
    @Autowired
    private TsBookMapper tsBookMapper;

    /**
     * 查询书籍管理
     * 
     * @param bianhao 书籍管理主键
     * @return 书籍管理
     */
    @Override
    public TsBook selectTsBookByBianhao(Long bianhao)
    {
        return tsBookMapper.selectTsBookByBianhao(bianhao);
    }

    /**
     * 查询书籍管理列表
     * 
     * @param tsBook 书籍管理
     * @return 书籍管理
     */
    @Override
    public List<TsBook> selectTsBookList(TsBook tsBook)
    {
        return tsBookMapper.selectTsBookList(tsBook);
    }

    /**
     * 新增书籍管理
     * 
     * @param tsBook 书籍管理
     * @return 结果
     */
    @Override
    public int insertTsBook(TsBook tsBook)
    {
        return tsBookMapper.insertTsBook(tsBook);
    }

    /**
     * 修改书籍管理
     * 
     * @param tsBook 书籍管理
     * @return 结果
     */
    @Override
    public int updateTsBook(TsBook tsBook)
    {
        return tsBookMapper.updateTsBook(tsBook);
    }

    /**
     * 批量删除书籍管理
     * 
     * @param bianhaos 需要删除的书籍管理主键
     * @return 结果
     */
    @Override
    public int deleteTsBookByBianhaos(Long[] bianhaos)
    {
        return tsBookMapper.deleteTsBookByBianhaos(bianhaos);
    }

    /**
     * 删除书籍管理信息
     * 
     * @param bianhao 书籍管理主键
     * @return 结果
     */
    @Override
    public int deleteTsBookByBianhao(Long bianhao)
    {
        return tsBookMapper.deleteTsBookByBianhao(bianhao);
    }
}
