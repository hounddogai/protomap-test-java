package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.text.Text;

/** A lenient remeasurement rollup. Its code is unique within a tenant. */
public final class LenientRemeasurementRollup {
    private String code;
    private final String label;
    private int updatedAt;
    private final boolean active;
    private final int durationMinutes;
    private final String externalRef;
    private final double ratio;
    private double budget;
    private final boolean visible;
    private LenientRemeasurementRollupStatus status;

    public LenientRemeasurementRollup(
            String code,
            String label,
            int updatedAt,
            boolean active,
            int durationMinutes,
            String externalRef,
            double ratio,
            double budget,
            boolean visible,
            LenientRemeasurementRollupStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.active = active;
        this.durationMinutes = durationMinutes;
        this.externalRef = externalRef;
        this.ratio = ratio;
        this.budget = budget;
        this.visible = visible;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isActive() {
        return active;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getRatio() {
        return ratio;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public boolean isVisible() {
        return visible;
    }

    public LenientRemeasurementRollupStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRemeasurementRollupStatus status) {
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

    public boolean canMoveTo(LenientRemeasurementRollupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LenientRemeasurementRollupStatus.REOPENED || next == LenientRemeasurementRollupStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == LenientRemeasurementRollupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LenientRemeasurementRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient remeasurement rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient remeasurement rollup", code);
    }

    public double netExposure() {
        return Math.round(((double) durationMinutes - (double) updatedAt) * 100.0) / 100.0;
    }

    public LenientRemeasurementRollup copy() {
        return new LenientRemeasurementRollup(
                code,
                label,
                updatedAt,
                active,
                durationMinutes,
                externalRef,
                ratio,
                budget,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
