package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.text.Text;

/** A sweep adjustment. Its code is unique within a tenant. */
public final class SweepAdjustment {
    private final String code;
    private final String label;
    private final double margin;
    private final double maximum;
    private final String title;
    private final double budget;
    private int version;
    private final String unit;
    private final double minimum;
    private SweepAdjustmentStatus status;

    public SweepAdjustment(
            String code,
            String label,
            double margin,
            double maximum,
            String title,
            double budget,
            int version,
            String unit,
            double minimum,
            SweepAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.maximum = maximum;
        this.title = title;
        this.budget = budget;
        this.version = version;
        this.unit = unit;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMargin() {
        return margin;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getUnit() {
        return unit;
    }

    public double getMinimum() {
        return minimum;
    }

    public SweepAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(SweepAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepAdjustmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SweepAdjustmentStatus.REJECTED || next == SweepAdjustmentStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == SweepAdjustmentStatus.REJECTED || next == SweepAdjustmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "sweep adjustment", code);
    }

    public double projectedVolume() {
        return Math.round(maximum * margin * 100.0) / 100.0;
    }

    public SweepAdjustment copy() {
        return new SweepAdjustment(code, label, margin, maximum, title, budget, version, unit, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
