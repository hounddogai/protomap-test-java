package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.text.Text;

/** A batched schedule ledger as the schedule team keeps it. */
public final class BatchedScheduleLedger {
    private final String code;
    private final String label;
    private final boolean pinned;
    private final String country;
    private final int bookingDate;
    private int expiresAt;
    private BatchedScheduleLedgerStatus status;

    public BatchedScheduleLedger(
            String code,
            String label,
            boolean pinned,
            String country,
            int bookingDate,
            int expiresAt,
            BatchedScheduleLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.country = country;
        this.bookingDate = bookingDate;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCountry() {
        return country;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public BatchedScheduleLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedScheduleLedgerStatus status) {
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

    public boolean canMoveTo(BatchedScheduleLedgerStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BatchedScheduleLedgerStatus.REVOKED;
            }
            case GRANTED -> {
                return next == BatchedScheduleLedgerStatus.REVOKED || next == BatchedScheduleLedgerStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == BatchedScheduleLedgerStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedScheduleLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched schedule ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedValue() {
        return Math.round((double) expiresAt * (double) bookingDate * 100.0) / 100.0;
    }

    public BatchedScheduleLedger copy() {
        return new BatchedScheduleLedger(code, label, pinned, country, bookingDate, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
