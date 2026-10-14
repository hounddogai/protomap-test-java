package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.text.Text;

/** A scheduled headcount plan manifest. Its code is unique within a tenant. */
public final class ScheduledHeadcountPlanManifest {
    private String code;
    private final String label;
    private final int priority;
    private int capacity;
    private String glAccount;
    private ScheduledHeadcountPlanManifestStatus status;

    public ScheduledHeadcountPlanManifest(
            String code,
            String label,
            int priority,
            int capacity,
            String glAccount,
            ScheduledHeadcountPlanManifestStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.capacity = capacity;
        this.glAccount = glAccount;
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

    public int getPriority() {
        return priority;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public ScheduledHeadcountPlanManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledHeadcountPlanManifestStatus status) {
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

    public boolean canMoveTo(ScheduledHeadcountPlanManifestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledHeadcountPlanManifestStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == ScheduledHeadcountPlanManifestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ScheduledHeadcountPlanManifestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledHeadcountPlanManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled headcount plan manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedValue() {
        return Math.round(((double) capacity + (double) priority) * 100.0) / 100.0;
    }

    public ScheduledHeadcountPlanManifest copy() {
        return new ScheduledHeadcountPlanManifest(code, label, priority, capacity, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
