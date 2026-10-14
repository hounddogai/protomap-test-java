package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.text.Text;

/** A fallback payment schedule manifest. Its code is unique within a tenant. */
public final class FallbackPaymentScheduleManifest {
    private final String code;
    private final String label;
    private final double principal;
    private final double interestRate;
    private final String externalRef;
    private FallbackPaymentScheduleManifestStatus status;

    public FallbackPaymentScheduleManifest(
            String code,
            String label,
            double principal,
            double interestRate,
            String externalRef,
            FallbackPaymentScheduleManifestStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.interestRate = interestRate;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public FallbackPaymentScheduleManifestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPaymentScheduleManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackPaymentScheduleManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FallbackPaymentScheduleManifestStatus.SCHEDULED || next == FallbackPaymentScheduleManifestStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == FallbackPaymentScheduleManifestStatus.COMPLETED || next == FallbackPaymentScheduleManifestStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == FallbackPaymentScheduleManifestStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == FallbackPaymentScheduleManifestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackPaymentScheduleManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback payment schedule manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round((interestRate + principal) * 100.0) / 100.0;
    }

    public FallbackPaymentScheduleManifest copy() {
        return new FallbackPaymentScheduleManifest(code, label, principal, interestRate, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
