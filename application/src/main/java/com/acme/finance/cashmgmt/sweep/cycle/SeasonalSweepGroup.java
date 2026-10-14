package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal sweep group and its current status. */
public final class SeasonalSweepGroup {
    private final String code;
    private String name;
    private final int limit;
    private int createdAt;
    private final int bookingDate;
    private final int batchSize;
    private SeasonalSweepGroupStatus status;

    public SeasonalSweepGroup(
            String code,
            String name,
            int limit,
            int createdAt,
            int bookingDate,
            int batchSize,
            SeasonalSweepGroupStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.createdAt = createdAt;
        this.bookingDate = bookingDate;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLimit() {
        return limit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public SeasonalSweepGroupStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalSweepGroupStatus status) {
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

    public boolean canMoveTo(SeasonalSweepGroupStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SeasonalSweepGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal sweep group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) createdAt - (double) batchSize) * 100.0) / 100.0;
    }

    public SeasonalSweepGroup copy() {
        return new SeasonalSweepGroup(code, name, limit, createdAt, bookingDate, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
