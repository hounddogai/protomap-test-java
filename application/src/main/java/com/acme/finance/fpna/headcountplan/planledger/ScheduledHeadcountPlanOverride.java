package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.text.Text;

/** A scheduled headcount plan override as the headcount plan team keeps it. */
public final class ScheduledHeadcountPlanOverride {
    private String code;
    private String label;
    private final int capacity;
    private int revision;
    private String name;
    private int startsAt;
    private ScheduledHeadcountPlanOverrideStatus status;

    public ScheduledHeadcountPlanOverride(
            String code,
            String label,
            int capacity,
            int revision,
            String name,
            int startsAt,
            ScheduledHeadcountPlanOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.revision = revision;
        this.name = name;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public ScheduledHeadcountPlanOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledHeadcountPlanOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledHeadcountPlanOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScheduledHeadcountPlanOverrideStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ScheduledHeadcountPlanOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledHeadcountPlanOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled headcount plan override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled headcount plan override", code);
    }

    public double netVolume() {
        return Math.round(((double) revision - (double) startsAt) * 100.0) / 100.0;
    }

    public ScheduledHeadcountPlanOverride copy() {
        return new ScheduledHeadcountPlanOverride(code, label, capacity, revision, name, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
