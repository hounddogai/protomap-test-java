package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.text.Text;

/** A fallback withholding exception. Its code is unique within a tenant. */
public final class FallbackWithholdingException {
    private final String code;
    private final String name;
    private final String invoiceRef;
    private final int tenorDays;
    private final String checksum;
    private final String summary;
    private final String entityCode;
    private final String reviewer;
    private final int quantity;
    private final double threshold;
    private FallbackWithholdingExceptionStatus status;

    public FallbackWithholdingException(
            String code,
            String name,
            String invoiceRef,
            int tenorDays,
            String checksum,
            String summary,
            String entityCode,
            String reviewer,
            int quantity,
            double threshold,
            FallbackWithholdingExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.tenorDays = tenorDays;
        this.checksum = checksum;
        this.summary = summary;
        this.entityCode = entityCode;
        this.reviewer = reviewer;
        this.quantity = quantity;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getSummary() {
        return summary;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getThreshold() {
        return threshold;
    }

    public FallbackWithholdingExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackWithholdingExceptionStatus status) {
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

    public boolean canMoveTo(FallbackWithholdingExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FallbackWithholdingExceptionStatus.PENDING || next == FallbackWithholdingExceptionStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == FallbackWithholdingExceptionStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FallbackWithholdingExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback withholding exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fallback withholding exception", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) quantity + (double) tenorDays) * 100.0) / 100.0;
    }

    public FallbackWithholdingException copy() {
        return new FallbackWithholdingException(
                code,
                name,
                invoiceRef,
                tenorDays,
                checksum,
                summary,
                entityCode,
                reviewer,
                quantity,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
