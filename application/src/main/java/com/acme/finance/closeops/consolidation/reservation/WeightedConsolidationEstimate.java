package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;

/** A weighted consolidation estimate as the consolidation team keeps it. */
public final class WeightedConsolidationEstimate {
    private String code;
    private final String label;
    private final int priority;
    private final boolean visible;
    private final double threshold;
    private WeightedConsolidationEstimateStatus status;

    public WeightedConsolidationEstimate(
            String code,
            String label,
            int priority,
            boolean visible,
            double threshold,
            WeightedConsolidationEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.visible = visible;
        this.threshold = threshold;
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

    public int getPriority() {
        return priority;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getThreshold() {
        return threshold;
    }

    public WeightedConsolidationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedConsolidationEstimateStatus status) {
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

    public boolean canMoveTo(WeightedConsolidationEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == WeightedConsolidationEstimateStatus.REOPENED || next == WeightedConsolidationEstimateStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == WeightedConsolidationEstimateStatus.RESOLVED || next == WeightedConsolidationEstimateStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == WeightedConsolidationEstimateStatus.REOPENED || next == WeightedConsolidationEstimateStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedConsolidationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted consolidation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedVolume() {
        return Math.round(((double) priority - threshold) * 100.0) / 100.0;
    }

    public WeightedConsolidationEstimate copy() {
        return new WeightedConsolidationEstimate(code, label, priority, visible, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
