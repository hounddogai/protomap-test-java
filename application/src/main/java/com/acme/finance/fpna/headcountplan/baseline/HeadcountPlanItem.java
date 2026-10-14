package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a headcount plan item and its current status. */
public final class HeadcountPlanItem {
    private final String code;
    private String title;
    private final double approvalLimit;
    private String reviewer;
    private double floorValue;
    private String label;
    private final String invoiceRef;
    private final double rate;
    private final double amount;
    private final double threshold;
    private HeadcountPlanItemStatus status;

    public HeadcountPlanItem(
            String code,
            String title,
            double approvalLimit,
            String reviewer,
            double floorValue,
            String label,
            String invoiceRef,
            double rate,
            double amount,
            double threshold,
            HeadcountPlanItemStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.reviewer = reviewer;
        this.floorValue = floorValue;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.rate = rate;
        this.amount = amount;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getRate() {
        return rate;
    }

    public double getAmount() {
        return amount;
    }

    public double getThreshold() {
        return threshold;
    }

    public HeadcountPlanItemStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanItemStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanItemStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == HeadcountPlanItemStatus.ACTIVE;
            }
            case PENDING -> {
                return next == HeadcountPlanItemStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == HeadcountPlanItemStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "headcount plan item", code);
    }

    public double projectedTotal() {
        return Math.round((threshold + rate) * 100.0) / 100.0;
    }

    public HeadcountPlanItem copy() {
        return new HeadcountPlanItem(
                code,
                title,
                approvalLimit,
                reviewer,
                floorValue,
                label,
                invoiceRef,
                rate,
                amount,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
