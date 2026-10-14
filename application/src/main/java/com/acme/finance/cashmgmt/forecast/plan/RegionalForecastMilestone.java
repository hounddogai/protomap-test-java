package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.text.Text;

/** A regional forecast milestone as the forecast team keeps it. */
public final class RegionalForecastMilestone {
    private String code;
    private final String label;
    private final String unit;
    private final int batchSize;
    private double floorValue;
    private RegionalForecastMilestoneStatus status;

    public RegionalForecastMilestone(
            String code,
            String label,
            String unit,
            int batchSize,
            double floorValue,
            RegionalForecastMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.batchSize = batchSize;
        this.floorValue = floorValue;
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

    public String getUnit() {
        return unit;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public RegionalForecastMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalForecastMilestoneStatus status) {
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

    public boolean canMoveTo(RegionalForecastMilestoneStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalForecastMilestoneStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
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
                return next == RegionalForecastMilestoneStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RegionalForecastMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional forecast milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedTotal() {
        return Math.round(floorValue * (double) batchSize * 100.0) / 100.0;
    }

    public RegionalForecastMilestone copy() {
        return new RegionalForecastMilestone(code, label, unit, batchSize, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
