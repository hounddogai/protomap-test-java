package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.text.Text;

/** A global commitment snapshot. Its code is unique within a tenant. */
public final class GlobalCommitmentSnapshot {
    private String code;
    private String label;
    private final int bookingDate;
    private String glAccount;
    private final double maximum;
    private GlobalCommitmentSnapshotStatus status;

    public GlobalCommitmentSnapshot(
            String code,
            String label,
            int bookingDate,
            String glAccount,
            double maximum,
            GlobalCommitmentSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.glAccount = glAccount;
        this.maximum = maximum;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getMaximum() {
        return maximum;
    }

    public GlobalCommitmentSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCommitmentSnapshotStatus status) {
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

    public boolean canMoveTo(GlobalCommitmentSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == GlobalCommitmentSnapshotStatus.REJECTED || next == GlobalCommitmentSnapshotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == GlobalCommitmentSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(GlobalCommitmentSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global commitment snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round((maximum + (double) bookingDate) * 100.0) / 100.0;
    }

    public GlobalCommitmentSnapshot copy() {
        return new GlobalCommitmentSnapshot(code, label, bookingDate, glAccount, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
