package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.text.Text;

/** One legacy allocation baseline, with what the planners need to act on it. */
public final class LegacyAllocationBaseline {
    private String code;
    private String name;
    private final int retries;
    private final String description;
    private final int tenorDays;
    private String invoiceRef;
    private final String label;
    private final String category;
    private double approvalLimit;
    private LegacyAllocationBaselineStatus status;

    public LegacyAllocationBaseline(
            String code,
            String name,
            int retries,
            String description,
            int tenorDays,
            String invoiceRef,
            String label,
            String category,
            double approvalLimit,
            LegacyAllocationBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.description = description;
        this.tenorDays = tenorDays;
        this.invoiceRef = invoiceRef;
        this.label = label;
        this.category = category;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRetries() {
        return retries;
    }

    public String getDescription() {
        return description;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public LegacyAllocationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAllocationBaselineStatus status) {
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

    public boolean canMoveTo(LegacyAllocationBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LegacyAllocationBaselineStatus.READY;
            }
            case WARMING -> {
                return next == LegacyAllocationBaselineStatus.DRAINING;
            }
            case READY -> {
                return next == LegacyAllocationBaselineStatus.DRAINING;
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

    public void moveTo(LegacyAllocationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy allocation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) tenorDays + approvalLimit) * 100.0) / 100.0;
    }

    public LegacyAllocationBaseline copy() {
        return new LegacyAllocationBaseline(
                code,
                name,
                retries,
                description,
                tenorDays,
                invoiceRef,
                label,
                category,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
