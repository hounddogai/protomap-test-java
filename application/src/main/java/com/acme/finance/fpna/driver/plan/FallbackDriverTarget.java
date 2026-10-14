package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.text.Text;

/** The record of a fallback driver target and its current status. */
public final class FallbackDriverTarget {
    private final String code;
    private final String name;
    private final double approvalLimit;
    private final int windowDays;
    private final double budget;
    private final int batchSize;
    private final double rate;
    private final boolean approved;
    private final String invoiceRef;
    private final boolean visible;
    private final double weight;
    private FallbackDriverTargetStatus status;

    public FallbackDriverTarget(
            String code,
            String name,
            double approvalLimit,
            int windowDays,
            double budget,
            int batchSize,
            double rate,
            boolean approved,
            String invoiceRef,
            boolean visible,
            double weight,
            FallbackDriverTargetStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.windowDays = windowDays;
        this.budget = budget;
        this.batchSize = batchSize;
        this.rate = rate;
        this.approved = approved;
        this.invoiceRef = invoiceRef;
        this.visible = visible;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getBudget() {
        return budget;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getRate() {
        return rate;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getWeight() {
        return weight;
    }

    public FallbackDriverTargetStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackDriverTargetStatus status) {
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

    public boolean canMoveTo(FallbackDriverTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FallbackDriverTargetStatus.RUNNING;
            }
            case RUNNING -> {
                return next == FallbackDriverTargetStatus.DONE;
            }
            case DONE -> {
                return next == FallbackDriverTargetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FallbackDriverTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback driver target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fallback driver target", code);
    }

    public double netLoad() {
        return Math.round((approvalLimit + weight) * 100.0) / 100.0;
    }

    public FallbackDriverTarget copy() {
        return new FallbackDriverTarget(
                code,
                name,
                approvalLimit,
                windowDays,
                budget,
                batchSize,
                rate,
                approved,
                invoiceRef,
                visible,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
