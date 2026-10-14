package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.text.Text;

/** A liquidity tier. Its code is unique within a tenant. */
public final class LiquidityTier {
    private String code;
    private final String label;
    private String entityCode;
    private final int durationMinutes;
    private String description;
    private final String summary;
    private final String ownerId;
    private LiquidityTierStatus status;

    public LiquidityTier(
            String code,
            String label,
            String entityCode,
            int durationMinutes,
            String description,
            String summary,
            String ownerId,
            LiquidityTierStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.durationMinutes = durationMinutes;
        this.description = description;
        this.summary = summary;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSummary() {
        return summary;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public LiquidityTierStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityTierStatus next) {
        switch (status) {
            case NEW -> {
                return next == LiquidityTierStatus.RUNNING || next == LiquidityTierStatus.FAILED;
            }
            case QUEUED -> {
                return next == LiquidityTierStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public LiquidityTier copy() {
        return new LiquidityTier(code, label, entityCode, durationMinutes, description, summary, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
