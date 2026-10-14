package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.text.Text;

/** One scheduled approval chain profile, with what the planners need to act on it. */
public final class ScheduledApprovalChainProfile {
    private final String code;
    private final String label;
    private final String timezone;
    private final double budget;
    private final String reviewer;
    private final double approvalLimit;
    private final String region;
    private final String ownerId;
    private int endsAt;
    private final int expiresAt;
    private final int retries;
    private ScheduledApprovalChainProfileStatus status;

    public ScheduledApprovalChainProfile(
            String code,
            String label,
            String timezone,
            double budget,
            String reviewer,
            double approvalLimit,
            String region,
            String ownerId,
            int endsAt,
            int expiresAt,
            int retries,
            ScheduledApprovalChainProfileStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.budget = budget;
        this.reviewer = reviewer;
        this.approvalLimit = approvalLimit;
        this.region = region;
        this.ownerId = ownerId;
        this.endsAt = endsAt;
        this.expiresAt = expiresAt;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getBudget() {
        return budget;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getRegion() {
        return region;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public int getRetries() {
        return retries;
    }

    public ScheduledApprovalChainProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledApprovalChainProfileStatus status) {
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

    public boolean canMoveTo(ScheduledApprovalChainProfileStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduledApprovalChainProfileStatus.READY || next == ScheduledApprovalChainProfileStatus.DRAINING;
            }
            case READY -> {
                return next == ScheduledApprovalChainProfileStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ScheduledApprovalChainProfileStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledApprovalChainProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled approval chain profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedExposure() {
        return Math.round(budget * (double) retries * 100.0) / 100.0;
    }

    public ScheduledApprovalChainProfile copy() {
        return new ScheduledApprovalChainProfile(
                code,
                label,
                timezone,
                budget,
                reviewer,
                approvalLimit,
                region,
                ownerId,
                endsAt,
                expiresAt,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
