package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;

/** A scheduled sweep template as the sweep team keeps it. */
public final class ScheduledSweepTemplate {
    private final String code;
    private final String label;
    private final int capacity;
    private final String region;
    private final String ownerId;
    private final String glAccount;
    private final String phone;
    private final double approvalLimit;
    private ScheduledSweepTemplateStatus status;

    public ScheduledSweepTemplate(
            String code,
            String label,
            int capacity,
            String region,
            String ownerId,
            String glAccount,
            String phone,
            double approvalLimit,
            ScheduledSweepTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.region = region;
        this.ownerId = ownerId;
        this.glAccount = glAccount;
        this.phone = phone;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getRegion() {
        return region;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getPhone() {
        return phone;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ScheduledSweepTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledSweepTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledSweepTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ScheduledSweepTemplateStatus.PUBLISHED || next == ScheduledSweepTemplateStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledSweepTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled sweep template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled sweep template", code);
    }

    public double weightedExposure() {
        return Math.round((approvalLimit + (double) capacity) * 100.0) / 100.0;
    }

    public ScheduledSweepTemplate copy() {
        return new ScheduledSweepTemplate(
                code,
                label,
                capacity,
                region,
                ownerId,
                glAccount,
                phone,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
