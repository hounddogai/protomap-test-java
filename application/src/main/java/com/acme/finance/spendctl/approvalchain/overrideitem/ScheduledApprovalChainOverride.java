package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.text.Text;

/** A scheduled approval chain override. Its code is unique within a tenant. */
public final class ScheduledApprovalChainOverride {
    private String code;
    private String label;
    private final boolean active;
    private final int priority;
    private int endsAt;
    private ScheduledApprovalChainOverrideStatus status;

    public ScheduledApprovalChainOverride(
            String code,
            String label,
            boolean active,
            int priority,
            int endsAt,
            ScheduledApprovalChainOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.priority = priority;
        this.endsAt = endsAt;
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

    public boolean isActive() {
        return active;
    }

    public int getPriority() {
        return priority;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public ScheduledApprovalChainOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledApprovalChainOverrideStatus status) {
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

    public boolean canMoveTo(ScheduledApprovalChainOverrideStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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
                return next == ScheduledApprovalChainOverrideStatus.DONE || next == ScheduledApprovalChainOverrideStatus.FAILED;
            }
            case DONE -> {
                return next == ScheduledApprovalChainOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledApprovalChainOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled approval chain override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled approval chain override", code);
    }

    public double effectiveLoad() {
        return Math.round((double) priority * (double) endsAt * 100.0) / 100.0;
    }

    public ScheduledApprovalChainOverride copy() {
        return new ScheduledApprovalChainOverride(code, label, active, priority, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
