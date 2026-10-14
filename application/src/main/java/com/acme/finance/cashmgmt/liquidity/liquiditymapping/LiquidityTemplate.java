package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A liquidity template. Its code is unique within a tenant. */
public final class LiquidityTemplate {
    private String code;
    private final String title;
    private final int valueDate;
    private final List<String> tags;
    private final int tenorDays;
    private int createdAt;
    private LiquidityTemplateStatus status;

    public LiquidityTemplate(
            String code,
            String title,
            int valueDate,
            List<String> tags,
            int tenorDays,
            int createdAt,
            LiquidityTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.tags = tags;
        this.tenorDays = tenorDays;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public LiquidityTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityTemplateStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LiquidityTemplateStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == LiquidityTemplateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netValue() {
        return Math.round(((double) tenorDays - (double) valueDate) * 100.0) / 100.0;
    }

    public LiquidityTemplate copy() {
        return new LiquidityTemplate(code, title, valueDate, tags, tenorDays, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
