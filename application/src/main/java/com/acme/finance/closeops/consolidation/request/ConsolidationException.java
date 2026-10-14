package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.text.Text;

/** One consolidation exception, with what the planners need to act on it. */
public final class ConsolidationException {
    private String code;
    private String label;
    private final String contactEmail;
    private int version;
    private String invoiceRef;
    private final String currency;
    private final double weight;
    private ConsolidationExceptionStatus status;

    public ConsolidationException(
            String code,
            String label,
            String contactEmail,
            int version,
            String invoiceRef,
            String currency,
            double weight,
            ConsolidationExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.version = version;
        this.invoiceRef = invoiceRef;
        this.currency = currency;
        this.weight = weight;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getCurrency() {
        return currency;
    }

    public double getWeight() {
        return weight;
    }

    public ConsolidationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationExceptionStatus status) {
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

    public boolean canMoveTo(ConsolidationExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ConsolidationExceptionStatus.IN_REVIEW || next == ConsolidationExceptionStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == ConsolidationExceptionStatus.REOPENED || next == ConsolidationExceptionStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == ConsolidationExceptionStatus.REOPENED || next == ConsolidationExceptionStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ConsolidationExceptionStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round(((double) version - weight) * 100.0) / 100.0;
    }

    public ConsolidationException copy() {
        return new ConsolidationException(code, label, contactEmail, version, invoiceRef, currency, weight, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
