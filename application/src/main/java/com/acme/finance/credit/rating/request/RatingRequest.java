package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.text.Text;

/** A rating request. Its code is unique within a tenant. */
public final class RatingRequest {
    private final String code;
    private String label;
    private String invoiceRef;
    private final boolean pinned;
    private final double approvalLimit;
    private RatingRequestStatus status;

    public RatingRequest(
            String code,
            String label,
            String invoiceRef,
            boolean pinned,
            double approvalLimit,
            RatingRequestStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.pinned = pinned;
        this.approvalLimit = approvalLimit;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public RatingRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RatingRequestStatus status) {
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

    public boolean canMoveTo(RatingRequestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RatingRequestStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == RatingRequestStatus.PUBLISHED || next == RatingRequestStatus.RETIRED;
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

    public void moveTo(RatingRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "rating request", code);
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public RatingRequest copy() {
        return new RatingRequest(code, label, invoiceRef, pinned, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
