package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.text.Text;

/** A global performance obligation agreement. Its code is unique within a tenant. */
public final class GlobalPerformanceObligationAgreement {
    private final String code;
    private String label;
    private final int attempts;
    private String source;
    private final boolean approved;
    private String ownerId;
    private final String description;
    private final String locale;
    private int revision;
    private final String invoiceRef;
    private GlobalPerformanceObligationAgreementStatus status;

    public GlobalPerformanceObligationAgreement(
            String code,
            String label,
            int attempts,
            String source,
            boolean approved,
            String ownerId,
            String description,
            String locale,
            int revision,
            String invoiceRef,
            GlobalPerformanceObligationAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.source = source;
        this.approved = approved;
        this.ownerId = ownerId;
        this.description = description;
        this.locale = locale;
        this.revision = revision;
        this.invoiceRef = invoiceRef;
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

    public int getAttempts() {
        return attempts;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getDescription() {
        return description;
    }

    public String getLocale() {
        return locale;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public GlobalPerformanceObligationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPerformanceObligationAgreementStatus status) {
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

    public boolean canMoveTo(GlobalPerformanceObligationAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                return next == GlobalPerformanceObligationAgreementStatus.READY;
            }
            case WARMING -> {
                return next == GlobalPerformanceObligationAgreementStatus.READY || next == GlobalPerformanceObligationAgreementStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(GlobalPerformanceObligationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global performance obligation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveValue() {
        return Math.round((double) attempts * (double) revision * 100.0) / 100.0;
    }

    public GlobalPerformanceObligationAgreement copy() {
        return new GlobalPerformanceObligationAgreement(
                code,
                label,
                attempts,
                source,
                approved,
                ownerId,
                description,
                locale,
                revision,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
