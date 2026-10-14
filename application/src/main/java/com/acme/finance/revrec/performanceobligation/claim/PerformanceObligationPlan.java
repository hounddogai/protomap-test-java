package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.text.Text;

/** A performance obligation plan as the performance obligation team keeps it. */
public final class PerformanceObligationPlan {
    private String code;
    private String label;
    private final int quantity;
    private double margin;
    private double maximum;
    private PerformanceObligationPlanStatus status;

    public PerformanceObligationPlan(
            String code,
            String label,
            int quantity,
            double margin,
            double maximum,
            PerformanceObligationPlanStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.margin = margin;
        this.maximum = maximum;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public PerformanceObligationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationPlanStatus status) {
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

    public boolean canMoveTo(PerformanceObligationPlanStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PerformanceObligationPlanStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((margin - maximum) * 100.0) / 100.0;
    }

    public PerformanceObligationPlan copy() {
        return new PerformanceObligationPlan(code, label, quantity, margin, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
