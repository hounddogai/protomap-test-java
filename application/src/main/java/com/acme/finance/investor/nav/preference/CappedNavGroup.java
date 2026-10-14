package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.text.Text;

/** The record of a capped nav group and its current status. */
public final class CappedNavGroup {
    private final String code;
    private String name;
    private final int bookingDate;
    private String segment;
    private double exposure;
    private int capacity;
    private final boolean visible;
    private CappedNavGroupStatus status;

    public CappedNavGroup(
            String code,
            String name,
            int bookingDate,
            String segment,
            double exposure,
            int capacity,
            boolean visible,
            CappedNavGroupStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.segment = segment;
        this.exposure = exposure;
        this.capacity = capacity;
        this.visible = visible;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public CappedNavGroupStatus getStatus() {
        return status;
    }

    public void setStatus(CappedNavGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedNavGroupStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CappedNavGroupStatus.APPROVED || next == CappedNavGroupStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedNavGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped nav group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped nav group", code);
    }

    public double weightedExposure() {
        return Math.round((exposure + (double) bookingDate) * 100.0) / 100.0;
    }

    public CappedNavGroup copy() {
        return new CappedNavGroup(code, name, bookingDate, segment, exposure, capacity, visible, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
