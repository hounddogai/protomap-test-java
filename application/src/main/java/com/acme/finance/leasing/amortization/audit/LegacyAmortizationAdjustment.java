package com.acme.finance.leasing.amortization.audit;

import com.acme.finance.kit.text.Text;

/** The record of a legacy amortization adjustment and its current status. */
public final class LegacyAmortizationAdjustment {
    private final String code;
    private final String label;
    private final String reviewer;
    private final String entityCode;
    private final double cost;
    private final int limit;
    private final double approvalLimit;
    private final String segment;
    private LegacyAmortizationAdjustmentStatus status;

    public LegacyAmortizationAdjustment(
            String code,
            String label,
            String reviewer,
            String entityCode,
            double cost,
            int limit,
            double approvalLimit,
            String segment,
            LegacyAmortizationAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.entityCode = entityCode;
        this.cost = cost;
        this.limit = limit;
        this.approvalLimit = approvalLimit;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCost() {
        return cost;
    }

    public int getLimit() {
        return limit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getSegment() {
        return segment;
    }

    public LegacyAmortizationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAmortizationAdjustmentStatus status) {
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

    public boolean canMoveTo(LegacyAmortizationAdjustmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LegacyAmortizationAdjustmentStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyAmortizationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy amortization adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netTotal() {
        return Math.round(((double) limit + cost) * 100.0) / 100.0;
    }

    public LegacyAmortizationAdjustment copy() {
        return new LegacyAmortizationAdjustment(
                code,
                label,
                reviewer,
                entityCode,
                cost,
                limit,
                approvalLimit,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
