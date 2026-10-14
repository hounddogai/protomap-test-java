package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.text.Text;

/** A approval chain bundle as the approval chain team keeps it. */
public final class ApprovalChainBundle {
    private String code;
    private String label;
    private String invoiceRef;
    private final double interestRate;
    private String entityCode;
    private final int limit;
    private final double approvalLimit;
    private ApprovalChainBundleStatus status;

    public ApprovalChainBundle(
            String code,
            String label,
            String invoiceRef,
            double interestRate,
            String entityCode,
            int limit,
            double approvalLimit,
            ApprovalChainBundleStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.interestRate = interestRate;
        this.entityCode = entityCode;
        this.limit = limit;
        this.approvalLimit = approvalLimit;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getLimit() {
        return limit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ApprovalChainBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainBundleStatus status) {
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

    public boolean canMoveTo(ApprovalChainBundleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ApprovalChainBundleStatus.REOPENED;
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

    public void moveTo(ApprovalChainBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedExposure() {
        return Math.round(interestRate * (double) limit * 100.0) / 100.0;
    }

    public ApprovalChainBundle copy() {
        return new ApprovalChainBundle(code, label, invoiceRef, interestRate, entityCode, limit, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
