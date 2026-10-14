package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.text.Text;

/** One legacy period close batch, with what the planners need to act on it. */
public final class LegacyPeriodCloseBatch {
    private final String code;
    private final String name;
    private final String category;
    private final double budget;
    private final int sequence;
    private final String contactEmail;
    private int updatedAt;
    private final int bookingDate;
    private final String timezone;
    private final String label;
    private LegacyPeriodCloseBatchStatus status;

    public LegacyPeriodCloseBatch(
            String code,
            String name,
            String category,
            double budget,
            int sequence,
            String contactEmail,
            int updatedAt,
            int bookingDate,
            String timezone,
            String label,
            LegacyPeriodCloseBatchStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.budget = budget;
        this.sequence = sequence;
        this.contactEmail = contactEmail;
        this.updatedAt = updatedAt;
        this.bookingDate = bookingDate;
        this.timezone = timezone;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getBudget() {
        return budget;
    }

    public int getSequence() {
        return sequence;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getLabel() {
        return label;
    }

    public LegacyPeriodCloseBatchStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPeriodCloseBatchStatus status) {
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

    public boolean canMoveTo(LegacyPeriodCloseBatchStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LegacyPeriodCloseBatchStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LegacyPeriodCloseBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy period close batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy period close batch", code);
    }

    public double weightedLoad() {
        return Math.round(((double) sequence - budget) * 100.0) / 100.0;
    }

    public LegacyPeriodCloseBatch copy() {
        return new LegacyPeriodCloseBatch(
                code,
                name,
                category,
                budget,
                sequence,
                contactEmail,
                updatedAt,
                bookingDate,
                timezone,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
