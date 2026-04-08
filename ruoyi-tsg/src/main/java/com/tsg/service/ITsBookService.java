package com.tsg.service;

import java.util.List;
import com.tsg.domain.TsBook;
import org.springframework.stereotype.Service;

/**
 * 书籍管理Service接口
 * 
 * @author xjh
 * @date 2026-04-08
 */

public interface ITsBookService 
{
    /**
     * 查询书籍管理
     * 
     * @param bianhao 书籍管理主键
     * @return 书籍管理
     */
    public TsBook selectTsBookByBianhao(Long bianhao);

    /**
     * 查询书籍管理列表
     * 
     * @param tsBook 书籍管理
     * @return 书籍管理集合
     */
    public List<TsBook> selectTsBookList(TsBook tsBook);

    /**
     * 新增书籍管理
     * 
     * @param tsBook 书籍管理
     * @return 结果
     */
    public int insertTsBook(TsBook tsBook);

    /**
     * 修改书籍管理
     * 
     * @param tsBook 书籍管理
     * @return 结果
     */
    public int updateTsBook(TsBook tsBook);

    /**
     * 批量删除书籍管理
     * 
     * @param bianhaos 需要删除的书籍管理主键集合
     * @return 结果
     */
    public int deleteTsBookByBianhaos(Long[] bianhaos);

    /**
     * 删除书籍管理信息
     * 
     * @param bianhao 书籍管理主键
     * @return 结果
     */
    public int deleteTsBookByBianhao(Long bianhao);
}
