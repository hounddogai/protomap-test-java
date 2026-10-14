package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.text.Text;

/** One global lease exception, with what the planners need to act on it. */
public final class GlobalLeaseException {
    private final String code;
    private final String title;
    private final double minimum;
    private final int retries;
    private final int valueDate;
    private final String segment;
    private final boolean approved;
    private final int quantity;
    private final int graceDays;
    private int startsAt;
    private GlobalLeaseExceptionStatus status;

    public GlobalLeaseException(
            String code,
            String title,
            double minimum,
            int retries,
            int valueDate,
            String segment,
            boolean approved,
            int quantity,
            int graceDays,
            int startsAt,
            GlobalLeaseExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.retries = retries;
        this.valueDate = valueDate;
        this.segment = segment;
        this.approved = approved;
        this.quantity = quantity;
        this.graceDays = graceDays;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getRetries() {
        return retries;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public GlobalLeaseExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalLeaseExceptionStatus status) {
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

    public boolean canMoveTo(GlobalLeaseExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalLeaseExceptionStatus.PENDING || next == GlobalLeaseExceptionStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == GlobalLeaseExceptionStatus.SUSPENDED || next == GlobalLeaseExceptionStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == GlobalLeaseExceptionStatus.SUSPENDED || next == GlobalLeaseExceptionStatus.CLOSED;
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

    public void moveTo(GlobalLeaseExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global lease exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "global lease exception", code);
    }

    public double effectiveValue() {
        return Math.round(((double) startsAt - minimum) * 100.0) / 100.0;
    }

    public GlobalLeaseException copy() {
        return new GlobalLeaseException(
                code,
                title,
                minimum,
                retries,
                valueDate,
                segment,
                approved,
                quantity,
                graceDays,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
