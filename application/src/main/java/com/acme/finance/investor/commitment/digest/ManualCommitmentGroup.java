package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.text.Text;

/** The record of a manual commitment group and its current status. */
public final class ManualCommitmentGroup {
    private final String code;
    private final String title;
    private final boolean visible;
    private final int attempts;
    private final int bookingDate;
    private ManualCommitmentGroupStatus status;

    public ManualCommitmentGroup(
            String code,
            String title,
            boolean visible,
            int attempts,
            int bookingDate,
            ManualCommitmentGroupStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.attempts = attempts;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ManualCommitmentGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCommitmentGroupStatus status) {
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

    public boolean canMoveTo(ManualCommitmentGroupStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualCommitmentGroupStatus.REVOKED || next == ManualCommitmentGroupStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == ManualCommitmentGroupStatus.REVOKED || next == ManualCommitmentGroupStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualCommitmentGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual commitment group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedValue() {
        return Math.round((double) attempts * (double) bookingDate * 100.0) / 100.0;
    }

    public ManualCommitmentGroup copy() {
        return new ManualCommitmentGroup(code, title, visible, attempts, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
