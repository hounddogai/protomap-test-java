package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;

/** One reconciliation agreement, with what the planners need to act on it. */
public final class ReconciliationAgreement {
    private final String code;
    private final String name;
    private final double interestRate;
    private final int durationMinutes;
    private final double minimum;
    private ReconciliationAgreementStatus status;

    public ReconciliationAgreement(
            String code,
            String name,
            double interestRate,
            int durationMinutes,
            double minimum,
            ReconciliationAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.durationMinutes = durationMinutes;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getMinimum() {
        return minimum;
    }

    public ReconciliationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationAgreementStatus status) {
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

    public boolean canMoveTo(ReconciliationAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ReconciliationAgreementStatus.DRAINING || next == ReconciliationAgreementStatus.STOPPED;
            }
            case WARMING -> {
                return next == ReconciliationAgreementStatus.DRAINING;
            }
            case READY -> {
                return next == ReconciliationAgreementStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ReconciliationAgreementStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "reconciliation agreement", code);
    }

    public double adjustedExposure() {
        return Math.round((minimum - interestRate) * 100.0) / 100.0;
    }

    public ReconciliationAgreement copy() {
        return new ReconciliationAgreement(code, name, interestRate, durationMinutes, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
