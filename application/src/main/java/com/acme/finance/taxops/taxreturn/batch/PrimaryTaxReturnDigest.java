package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.text.Text;

/** A primary tax return digest. Its code is unique within a tenant. */
public final class PrimaryTaxReturnDigest {
    private final String code;
    private final String title;
    private final double threshold;
    private final String invoiceRef;
    private final double approvalLimit;
    private PrimaryTaxReturnDigestStatus status;

    public PrimaryTaxReturnDigest(
            String code,
            String title,
            double threshold,
            String invoiceRef,
            double approvalLimit,
            PrimaryTaxReturnDigestStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.invoiceRef = invoiceRef;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PrimaryTaxReturnDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryTaxReturnDigestStatus status) {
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

    public boolean canMoveTo(PrimaryTaxReturnDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PrimaryTaxReturnDigestStatus.WITHDRAWN;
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

    public void moveTo(PrimaryTaxReturnDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary tax return digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveExposure() {
        return Math.round(threshold * approvalLimit * 100.0) / 100.0;
    }

    public PrimaryTaxReturnDigest copy() {
        return new PrimaryTaxReturnDigest(code, title, threshold, invoiceRef, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
