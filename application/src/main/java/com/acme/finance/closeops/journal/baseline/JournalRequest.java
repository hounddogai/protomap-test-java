package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.text.Text;

/** A journal request as the journal team keeps it. */
public final class JournalRequest {
    private final String code;
    private final String title;
    private final String currency;
    private final String ownerId;
    private final double threshold;
    private final String unit;
    private final double interestRate;
    private final boolean active;
    private JournalRequestStatus status;

    public JournalRequest(
            String code,
            String title,
            String currency,
            String ownerId,
            double threshold,
            String unit,
            double interestRate,
            boolean active,
            JournalRequestStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.ownerId = ownerId;
        this.threshold = threshold;
        this.unit = unit;
        this.interestRate = interestRate;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getUnit() {
        return unit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isActive() {
        return active;
    }

    public JournalRequestStatus getStatus() {
        return status;
    }

    public void setStatus(JournalRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalRequestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == JournalRequestStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == JournalRequestStatus.SUSPENDED || next == JournalRequestStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(JournalRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "journal request", code);
    }

    public double netLoad() {
        return Math.round((threshold - interestRate) * 100.0) / 100.0;
    }

    public JournalRequest copy() {
        return new JournalRequest(code, title, currency, ownerId, threshold, unit, interestRate, active, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
