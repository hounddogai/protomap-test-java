package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.text.Text;

/** A lease agreement. Its code is unique within a tenant. */
public final class LeaseAgreement {
    private final String code;
    private final String name;
    private final int attempts;
    private final int bookingDate;
    private final String notes;
    private LeaseAgreementStatus status;

    public LeaseAgreement(
            String code,
            String name,
            int attempts,
            int bookingDate,
            String notes,
            LeaseAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.bookingDate = bookingDate;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getNotes() {
        return notes;
    }

    public LeaseAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseAgreementStatus status) {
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

    public boolean canMoveTo(LeaseAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LeaseAgreementStatus.DRAINING || next == LeaseAgreementStatus.STOPPED;
            }
            case WARMING -> {
                return next == LeaseAgreementStatus.READY || next == LeaseAgreementStatus.DRAINING;
            }
            case READY -> {
                return next == LeaseAgreementStatus.DRAINING || next == LeaseAgreementStatus.STOPPED;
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

    public void moveTo(LeaseAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lease agreement", code);
    }

    public double effectiveValue() {
        return Math.round((double) bookingDate * (double) attempts * 100.0) / 100.0;
    }

    public LeaseAgreement copy() {
        return new LeaseAgreement(code, name, attempts, bookingDate, notes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
