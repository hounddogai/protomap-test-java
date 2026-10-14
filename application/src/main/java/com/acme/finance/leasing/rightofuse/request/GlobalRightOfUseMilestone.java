package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.text.Text;

/** A global right of use milestone as the right of use team keeps it. */
public final class GlobalRightOfUseMilestone {
    private final String code;
    private final String label;
    private final String ownerId;
    private int capacity;
    private final int graceDays;
    private final boolean approved;
    private String notes;
    private GlobalRightOfUseMilestoneStatus status;

    public GlobalRightOfUseMilestone(
            String code,
            String label,
            String ownerId,
            int capacity,
            int graceDays,
            boolean approved,
            String notes,
            GlobalRightOfUseMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.capacity = capacity;
        this.graceDays = graceDays;
        this.approved = approved;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public GlobalRightOfUseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalRightOfUseMilestoneStatus status) {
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

    public boolean canMoveTo(GlobalRightOfUseMilestoneStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalRightOfUseMilestoneStatus.SCHEDULED || next == GlobalRightOfUseMilestoneStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalRightOfUseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global right of use milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round(((double) graceDays - (double) capacity) * 100.0) / 100.0;
    }

    public GlobalRightOfUseMilestone copy() {
        return new GlobalRightOfUseMilestone(code, label, ownerId, capacity, graceDays, approved, notes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
