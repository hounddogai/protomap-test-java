package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.text.Text;

/** A right of use bundle. Its code is unique within a tenant. */
public final class RightOfUseBundle {
    private String code;
    private final String name;
    private final boolean archived;
    private int updatedAt;
    private double minimum;
    private final boolean visible;
    private final int bookingDate;
    private final int priority;
    private RightOfUseBundleStatus status;

    public RightOfUseBundle(
            String code,
            String name,
            boolean archived,
            int updatedAt,
            double minimum,
            boolean visible,
            int bookingDate,
            int priority,
            RightOfUseBundleStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.updatedAt = updatedAt;
        this.minimum = minimum;
        this.visible = visible;
        this.bookingDate = bookingDate;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getPriority() {
        return priority;
    }

    public RightOfUseBundleStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseBundleStatus status) {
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

    public boolean canMoveTo(RightOfUseBundleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RightOfUseBundleStatus.STOPPED;
            }
            case WARMING -> {
                return next == RightOfUseBundleStatus.READY;
            }
            case READY -> {
                return next == RightOfUseBundleStatus.DRAINING || next == RightOfUseBundleStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RightOfUseBundleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netVolume() {
        return Math.round((double) updatedAt * minimum * 100.0) / 100.0;
    }

    public RightOfUseBundle copy() {
        return new RightOfUseBundle(code, name, archived, updatedAt, minimum, visible, bookingDate, priority, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
