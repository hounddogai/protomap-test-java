package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.text.Text;

/** A performance obligation agreement. Its code is unique within a tenant. */
public final class PerformanceObligationAgreement {
    private String code;
    private final String label;
    private String ownerId;
    private final String notes;
    private final String locale;
    private final String entityCode;
    private final int attempts;
    private PerformanceObligationAgreementStatus status;

    public PerformanceObligationAgreement(
            String code,
            String label,
            String ownerId,
            String notes,
            String locale,
            String entityCode,
            int attempts,
            PerformanceObligationAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.notes = notes;
        this.locale = locale;
        this.entityCode = entityCode;
        this.attempts = attempts;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getNotes() {
        return notes;
    }

    public String getLocale() {
        return locale;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public PerformanceObligationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationAgreementStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PerformanceObligationAgreementStatus.GRANTED;
            }
            case GRANTED -> {
                return next == PerformanceObligationAgreementStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PerformanceObligationAgreementStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "performance obligation agreement", code);
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public PerformanceObligationAgreement copy() {
        return new PerformanceObligationAgreement(code, label, ownerId, notes, locale, entityCode, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
