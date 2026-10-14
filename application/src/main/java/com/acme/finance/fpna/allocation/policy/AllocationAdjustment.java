package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.text.Text;

/** A allocation adjustment. Its code is unique within a tenant. */
public final class AllocationAdjustment {
    private final String code;
    private String name;
    private String timezone;
    private final double fxRate;
    private final boolean archived;
    private final boolean pinned;
    private AllocationAdjustmentStatus status;

    public AllocationAdjustment(
            String code,
            String name,
            String timezone,
            double fxRate,
            boolean archived,
            boolean pinned,
            AllocationAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.fxRate = fxRate;
        this.archived = archived;
        this.pinned = pinned;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isPinned() {
        return pinned;
    }

    public AllocationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationAdjustmentStatus status) {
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

    public boolean canMoveTo(AllocationAdjustmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AllocationAdjustmentStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == AllocationAdjustmentStatus.REOPENED || next == AllocationAdjustmentStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == AllocationAdjustmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AllocationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "allocation adjustment", code);
    }

    public double measuredValue() {
        return fxRate;
    }

    public AllocationAdjustment copy() {
        return new AllocationAdjustment(code, name, timezone, fxRate, archived, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
