package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.text.Text;

/** One remeasurement allocation, with what the planners need to act on it. */
public final class RemeasurementAllocation {
    private final String code;
    private final String name;
    private final String notes;
    private final String glAccount;
    private int expiresAt;
    private final int windowDays;
    private final int bookingDate;
    private int revision;
    private final int quantity;
    private final String source;
    private RemeasurementAllocationStatus status;

    public RemeasurementAllocation(
            String code,
            String name,
            String notes,
            String glAccount,
            int expiresAt,
            int windowDays,
            int bookingDate,
            int revision,
            int quantity,
            String source,
            RemeasurementAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.glAccount = glAccount;
        this.expiresAt = expiresAt;
        this.windowDays = windowDays;
        this.bookingDate = bookingDate;
        this.revision = revision;
        this.quantity = quantity;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public RemeasurementAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementAllocationStatus status) {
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

    public boolean canMoveTo(RemeasurementAllocationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RemeasurementAllocationStatus.WARMING || next == RemeasurementAllocationStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RemeasurementAllocationStatus.DRAINING || next == RemeasurementAllocationStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RemeasurementAllocationStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) revision - (double) bookingDate) * 100.0) / 100.0;
    }

    public RemeasurementAllocation copy() {
        return new RemeasurementAllocation(
                code,
                name,
                notes,
                glAccount,
                expiresAt,
                windowDays,
                bookingDate,
                revision,
                quantity,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
