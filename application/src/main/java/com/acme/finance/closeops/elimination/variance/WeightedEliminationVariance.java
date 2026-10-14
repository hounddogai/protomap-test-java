package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.text.Text;

/** One weighted elimination variance, with what the planners need to act on it. */
public final class WeightedEliminationVariance {
    private final String code;
    private String label;
    private double ceiling;
    private final double ratio;
    private double floorValue;
    private final int capacity;
    private WeightedEliminationVarianceStatus status;

    public WeightedEliminationVariance(
            String code,
            String label,
            double ceiling,
            double ratio,
            double floorValue,
            int capacity,
            WeightedEliminationVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.ratio = ratio;
        this.floorValue = floorValue;
        this.capacity = capacity;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getRatio() {
        return ratio;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getCapacity() {
        return capacity;
    }

    public WeightedEliminationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedEliminationVarianceStatus status) {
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

    public boolean canMoveTo(WeightedEliminationVarianceStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedEliminationVarianceStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == WeightedEliminationVarianceStatus.DONE;
            }
            case DONE -> {
                return next == WeightedEliminationVarianceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WeightedEliminationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted elimination variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netValue() {
        return Math.round((ceiling - ratio) * 100.0) / 100.0;
    }

    public WeightedEliminationVariance copy() {
        return new WeightedEliminationVariance(code, label, ceiling, ratio, floorValue, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
