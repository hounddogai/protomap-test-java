package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a manual distribution allocation and its current status. */
public final class ManualDistributionAllocation {
    private String code;
    private String name;
    private final boolean archived;
    private String timezone;
    private final boolean active;
    private final int capacity;
    private ManualDistributionAllocationStatus status;

    public ManualDistributionAllocation(
            String code,
            String name,
            boolean archived,
            String timezone,
            boolean active,
            int capacity,
            ManualDistributionAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.timezone = timezone;
        this.active = active;
        this.capacity = capacity;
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

    public void setName(String name) {
        this.name = name;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public boolean isActive() {
        return active;
    }

    public int getCapacity() {
        return capacity;
    }

    public ManualDistributionAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ManualDistributionAllocationStatus status) {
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

    public boolean canMoveTo(ManualDistributionAllocationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ManualDistributionAllocationStatus.WARMING;
            }
            case WARMING -> {
                return next == ManualDistributionAllocationStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ManualDistributionAllocationStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ManualDistributionAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual distribution allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual distribution allocation", code);
    }

    public double measuredValue() {
        return (double) capacity;
    }

    public ManualDistributionAllocation copy() {
        return new ManualDistributionAllocation(code, name, archived, timezone, active, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
