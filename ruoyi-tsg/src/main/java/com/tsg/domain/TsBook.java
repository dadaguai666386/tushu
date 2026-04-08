package com.tsg.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 书籍管理对象 ts_book
 * 
 * @author xjh
 * @date 2026-04-08
 */
public class TsBook extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long bianhao;

    /** 书名 */
    @Excel(name = "书名")
    private String name;

    /** 图片 */
    @Excel(name = "图片")
    private String image;

    /** 类型 */
    @Excel(name = "类型")
    private Long typeId;

    public void setBianhao(Long bianhao) 
    {
        this.bianhao = bianhao;
    }

    public Long getBianhao() 
    {
        return bianhao;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setImage(String image) 
    {
        this.image = image;
    }

    public String getImage() 
    {
        return image;
    }

    public void setTypeId(Long typeId) 
    {
        this.typeId = typeId;
    }

    public Long getTypeId() 
    {
        return typeId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("bianhao", getBianhao())
            .append("name", getName())
            .append("image", getImage())
            .append("typeId", getTypeId())
            .toString();
    }
}
