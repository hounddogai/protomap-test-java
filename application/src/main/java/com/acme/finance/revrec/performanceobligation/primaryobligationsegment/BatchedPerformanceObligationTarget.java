package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.text.Text;

/** A batched performance obligation target. Its code is unique within a tenant. */
public final class BatchedPerformanceObligationTarget {
    private final String code;
    private String label;
    private double taxRate;
    private final String entityCode;
    private int windowDays;
    private String costCenter;
    private BatchedPerformanceObligationTargetStatus status;

    public BatchedPerformanceObligationTarget(
            String code,
            String label,
            double taxRate,
            String entityCode,
            int windowDays,
            String costCenter,
            BatchedPerformanceObligationTargetStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.entityCode = entityCode;
        this.windowDays = windowDays;
        this.costCenter = costCenter;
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

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public BatchedPerformanceObligationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPerformanceObligationTargetStatus status) {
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

    public boolean canMoveTo(BatchedPerformanceObligationTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == BatchedPerformanceObligationTargetStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedPerformanceObligationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched performance obligation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched performance obligation target", code);
    }

    public double effectiveValue() {
        return Math.round((taxRate + (double) windowDays) * 100.0) / 100.0;
    }

    public BatchedPerformanceObligationTarget copy() {
        return new BatchedPerformanceObligationTarget(code, label, taxRate, entityCode, windowDays, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
