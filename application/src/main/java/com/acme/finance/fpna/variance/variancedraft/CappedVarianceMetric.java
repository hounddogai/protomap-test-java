package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.text.Text;

/** One capped variance metric, with what the planners need to act on it. */
public final class CappedVarianceMetric {
    private final String code;
    private final String label;
    private final String ownerId;
    private final int quantity;
    private final double budget;
    private CappedVarianceMetricStatus status;

    public CappedVarianceMetric(
            String code,
            String label,
            String ownerId,
            int quantity,
            double budget,
            CappedVarianceMetricStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.quantity = quantity;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBudget() {
        return budget;
    }

    public CappedVarianceMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CappedVarianceMetricStatus status) {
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

    public boolean canMoveTo(CappedVarianceMetricStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == CappedVarianceMetricStatus.DRAINING;
            }
            case READY -> {
                return next == CappedVarianceMetricStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedVarianceMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped variance metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped variance metric", code);
    }

    public double effectiveTotal() {
        return Math.round((budget + (double) quantity) * 100.0) / 100.0;
    }

    public CappedVarianceMetric copy() {
        return new CappedVarianceMetric(code, label, ownerId, quantity, budget, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
