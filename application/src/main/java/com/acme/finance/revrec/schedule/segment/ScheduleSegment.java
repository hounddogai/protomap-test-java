package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.text.Text;

/** The record of a schedule segment and its current status. */
public final class ScheduleSegment {
    private final String code;
    private final String name;
    private final double minimum;
    private int updatedAt;
    private final String ledgerCode;
    private final String phone;
    private final int capacity;
    private int revision;
    private ScheduleSegmentStatus status;

    public ScheduleSegment(
            String code,
            String name,
            double minimum,
            int updatedAt,
            String ledgerCode,
            String phone,
            int capacity,
            int revision,
            ScheduleSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.updatedAt = updatedAt;
        this.ledgerCode = ledgerCode;
        this.phone = phone;
        this.capacity = capacity;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getPhone() {
        return phone;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public ScheduleSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ScheduleSegmentStatus.RESOLVED || next == ScheduleSegmentStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ScheduleSegmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netValue() {
        return Math.round(((double) capacity + minimum) * 100.0) / 100.0;
    }

    public ScheduleSegment copy() {
        return new ScheduleSegment(code, name, minimum, updatedAt, ledgerCode, phone, capacity, revision, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
