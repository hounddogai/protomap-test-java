package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.text.Text;

/** A legacy liquidity threshold. Its code is unique within a tenant. */
public final class LegacyLiquidityThreshold {
    private final String code;
    private String label;
    private double minimum;
    private final int durationMinutes;
    private int version;
    private double budget;
    private final boolean archived;
    private LegacyLiquidityThresholdStatus status;

    public LegacyLiquidityThreshold(
            String code,
            String label,
            double minimum,
            int durationMinutes,
            int version,
            double budget,
            boolean archived,
            LegacyLiquidityThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.durationMinutes = durationMinutes;
        this.version = version;
        this.budget = budget;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public boolean isArchived() {
        return archived;
    }

    public LegacyLiquidityThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyLiquidityThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyLiquidityThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LegacyLiquidityThresholdStatus.IN_REVIEW || next == LegacyLiquidityThresholdStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == LegacyLiquidityThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LegacyLiquidityThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy liquidity threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy liquidity threshold", code);
    }

    public double adjustedTotal() {
        return Math.round((double) durationMinutes * budget * 100.0) / 100.0;
    }

    public LegacyLiquidityThreshold copy() {
        return new LegacyLiquidityThreshold(code, label, minimum, durationMinutes, version, budget, archived, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
