package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.text.Text;

/** The record of a manual lease exception and its current status. */
public final class ManualLeaseException {
    private final String code;
    private final String title;
    private final String timezone;
    private int startsAt;
    private final int expiresAt;
    private final String externalRef;
    private final boolean archived;
    private final String currency;
    private ManualLeaseExceptionStatus status;

    public ManualLeaseException(
            String code,
            String title,
            String timezone,
            int startsAt,
            int expiresAt,
            String externalRef,
            boolean archived,
            String currency,
            ManualLeaseExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.startsAt = startsAt;
        this.expiresAt = expiresAt;
        this.externalRef = externalRef;
        this.archived = archived;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCurrency() {
        return currency;
    }

    public ManualLeaseExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLeaseExceptionStatus status) {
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

    public boolean canMoveTo(ManualLeaseExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ManualLeaseExceptionStatus.WARMING;
            }
            case WARMING -> {
                return next == ManualLeaseExceptionStatus.READY;
            }
            case READY -> {
                return next == ManualLeaseExceptionStatus.DRAINING || next == ManualLeaseExceptionStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ManualLeaseExceptionStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ManualLeaseExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual lease exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) startsAt - (double) expiresAt) * 100.0) / 100.0;
    }

    public ManualLeaseException copy() {
        return new ManualLeaseException(
                code,
                title,
                timezone,
                startsAt,
                expiresAt,
                externalRef,
                archived,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
