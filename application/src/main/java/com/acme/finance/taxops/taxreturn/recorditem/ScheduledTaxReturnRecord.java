package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled tax return record and its current status. */
public final class ScheduledTaxReturnRecord {
    private final String code;
    private final String title;
    private int expiresAt;
    private final int priority;
    private final int startsAt;
    private final double threshold;
    private final double maximum;
    private final int updatedAt;
    private final String counterparty;
    private ScheduledTaxReturnRecordStatus status;

    public ScheduledTaxReturnRecord(
            String code,
            String title,
            int expiresAt,
            int priority,
            int startsAt,
            double threshold,
            double maximum,
            int updatedAt,
            String counterparty,
            ScheduledTaxReturnRecordStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.priority = priority;
        this.startsAt = startsAt;
        this.threshold = threshold;
        this.maximum = maximum;
        this.updatedAt = updatedAt;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getPriority() {
        return priority;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public ScheduledTaxReturnRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledTaxReturnRecordStatus status) {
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

    public boolean canMoveTo(ScheduledTaxReturnRecordStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduledTaxReturnRecordStatus.READY || next == ScheduledTaxReturnRecordStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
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

    public void moveTo(ScheduledTaxReturnRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled tax return record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scheduled tax return record", code);
    }

    public double projectedVolume() {
        return Math.round(((double) updatedAt - (double) startsAt) * 100.0) / 100.0;
    }

    public ScheduledTaxReturnRecord copy() {
        return new ScheduledTaxReturnRecord(
                code,
                title,
                expiresAt,
                priority,
                startsAt,
                threshold,
                maximum,
                updatedAt,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
