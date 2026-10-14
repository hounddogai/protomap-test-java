package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a regional allocation agreement and its current status. */
public final class RegionalAllocationAgreement {
    private String code;
    private String label;
    private String invoiceRef;
    private final double taxRate;
    private final int attempts;
    private final String source;
    private final String segment;
    private RegionalAllocationAgreementStatus status;

    public RegionalAllocationAgreement(
            String code,
            String label,
            String invoiceRef,
            double taxRate,
            int attempts,
            String source,
            String segment,
            RegionalAllocationAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.taxRate = taxRate;
        this.attempts = attempts;
        this.source = source;
        this.segment = segment;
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

    public double getTaxRate() {
        return taxRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getSource() {
        return source;
    }

    public String getSegment() {
        return segment;
    }

    public RegionalAllocationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAllocationAgreementStatus status) {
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

    public boolean canMoveTo(RegionalAllocationAgreementStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalAllocationAgreementStatus.IN_REVIEW || next == RegionalAllocationAgreementStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == RegionalAllocationAgreementStatus.RESOLVED || next == RegionalAllocationAgreementStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == RegionalAllocationAgreementStatus.ARCHIVED;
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

    public void moveTo(RegionalAllocationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional allocation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "regional allocation agreement", code);
    }

    public double netTotal() {
        return Math.round(((double) attempts - taxRate) * 100.0) / 100.0;
    }

    public RegionalAllocationAgreement copy() {
        return new RegionalAllocationAgreement(code, label, invoiceRef, taxRate, attempts, source, segment, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
