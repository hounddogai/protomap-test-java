package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A scheduled liquidity rollup. Its code is unique within a tenant. */
public final class ScheduledLiquidityRollup {
    private final String code;
    private final String label;
    private final int priority;
    private final int tenorDays;
    private final String country;
    private double principal;
    private final List<String> tags;
    private final boolean archived;
    private final double rate;
    private final int batchSize;
    private ScheduledLiquidityRollupStatus status;

    public ScheduledLiquidityRollup(
            String code,
            String label,
            int priority,
            int tenorDays,
            String country,
            double principal,
            List<String> tags,
            boolean archived,
            double rate,
            int batchSize,
            ScheduledLiquidityRollupStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.tenorDays = tenorDays;
        this.country = country;
        this.principal = principal;
        this.tags = tags;
        this.archived = archived;
        this.rate = rate;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCountry() {
        return country;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getRate() {
        return rate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public ScheduledLiquidityRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledLiquidityRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledLiquidityRollupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ScheduledLiquidityRollupStatus.WARMING || next == ScheduledLiquidityRollupStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ScheduledLiquidityRollupStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ScheduledLiquidityRollupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledLiquidityRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled liquidity rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(((double) priority - rate) * 100.0) / 100.0;
    }

    public ScheduledLiquidityRollup copy() {
        return new ScheduledLiquidityRollup(
                code,
                label,
                priority,
                tenorDays,
                country,
                principal,
                tags,
                archived,
                rate,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
