package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.text.Text;

/** A legacy commitment baseline as the commitment team keeps it. */
public final class LegacyCommitmentBaseline {
    private final String code;
    private final String name;
    private final int attempts;
    private final String glAccount;
    private final int bookingDate;
    private LegacyCommitmentBaselineStatus status;

    public LegacyCommitmentBaseline(
            String code,
            String name,
            int attempts,
            String glAccount,
            int bookingDate,
            LegacyCommitmentBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.glAccount = glAccount;
        this.bookingDate = bookingDate;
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

    public String getGlAccount() {
        return glAccount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public LegacyCommitmentBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCommitmentBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyCommitmentBaselineStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LegacyCommitmentBaselineStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LegacyCommitmentBaselineStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCommitmentBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy commitment baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveVolume() {
        return Math.round(((double) bookingDate - (double) attempts) * 100.0) / 100.0;
    }

    public LegacyCommitmentBaseline copy() {
        return new LegacyCommitmentBaseline(code, name, attempts, glAccount, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
