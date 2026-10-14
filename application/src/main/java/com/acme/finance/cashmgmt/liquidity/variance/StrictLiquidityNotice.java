package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.text.Text;

/** A strict liquidity notice as the liquidity team keeps it. */
public final class StrictLiquidityNotice {
    private String code;
    private String name;
    private final String fiscalPeriod;
    private final boolean active;
    private int revision;
    private int expiresAt;
    private final double maximum;
    private final int updatedAt;
    private final int valueDate;
    private final int limit;
    private final int windowDays;
    private StrictLiquidityNoticeStatus status;

    public StrictLiquidityNotice(
            String code,
            String name,
            String fiscalPeriod,
            boolean active,
            int revision,
            int expiresAt,
            double maximum,
            int updatedAt,
            int valueDate,
            int limit,
            int windowDays,
            StrictLiquidityNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.active = active;
        this.revision = revision;
        this.expiresAt = expiresAt;
        this.maximum = maximum;
        this.updatedAt = updatedAt;
        this.valueDate = valueDate;
        this.limit = limit;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isActive() {
        return active;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getLimit() {
        return limit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public StrictLiquidityNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(StrictLiquidityNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictLiquidityNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == StrictLiquidityNoticeStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictLiquidityNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict liquidity notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round(((double) limit + (double) windowDays) * 100.0) / 100.0;
    }

    public StrictLiquidityNotice copy() {
        return new StrictLiquidityNotice(
                code,
                name,
                fiscalPeriod,
                active,
                revision,
                expiresAt,
                maximum,
                updatedAt,
                valueDate,
                limit,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
