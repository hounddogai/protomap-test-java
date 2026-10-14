package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.text.Text;

/** A allocation group. Its code is unique within a tenant. */
public final class AllocationGroup {
    private String code;
    private String title;
    private final boolean approved;
    private final double floorValue;
    private final String locale;
    private final int retries;
    private final boolean active;
    private int sequence;
    private AllocationGroupStatus status;

    public AllocationGroup(
            String code,
            String title,
            boolean approved,
            double floorValue,
            String locale,
            int retries,
            boolean active,
            int sequence,
            AllocationGroupStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.floorValue = floorValue;
        this.locale = locale;
        this.retries = retries;
        this.active = active;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getLocale() {
        return locale;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isActive() {
        return active;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public AllocationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationGroupStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == AllocationGroupStatus.COMPLETED || next == AllocationGroupStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == AllocationGroupStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == AllocationGroupStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AllocationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "allocation group", code);
    }

    public double projectedLoad() {
        return Math.round((floorValue - (double) sequence) * 100.0) / 100.0;
    }

    public AllocationGroup copy() {
        return new AllocationGroup(code, title, approved, floorValue, locale, retries, active, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
