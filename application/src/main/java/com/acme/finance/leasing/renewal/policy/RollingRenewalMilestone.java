package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.text.Text;

/** A rolling renewal milestone. Its code is unique within a tenant. */
public final class RollingRenewalMilestone {
    private String code;
    private String name;
    private final String entityCode;
    private int updatedAt;
    private int durationMinutes;
    private RollingRenewalMilestoneStatus status;

    public RollingRenewalMilestone(
            String code,
            String name,
            String entityCode,
            int updatedAt,
            int durationMinutes,
            RollingRenewalMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.updatedAt = updatedAt;
        this.durationMinutes = durationMinutes;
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

    public String getEntityCode() {
        return entityCode;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public RollingRenewalMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RollingRenewalMilestoneStatus status) {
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

    public boolean canMoveTo(RollingRenewalMilestoneStatus next) {
        switch (status) {
            case NEW -> {
                return next == RollingRenewalMilestoneStatus.RUNNING;
            }
            case QUEUED -> {
                return next == RollingRenewalMilestoneStatus.RUNNING || next == RollingRenewalMilestoneStatus.DONE;
            }
            case RUNNING -> {
                return next == RollingRenewalMilestoneStatus.DONE || next == RollingRenewalMilestoneStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingRenewalMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling renewal milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) durationMinutes + (double) updatedAt) * 100.0) / 100.0;
    }

    public RollingRenewalMilestone copy() {
        return new RollingRenewalMilestone(code, name, entityCode, updatedAt, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
