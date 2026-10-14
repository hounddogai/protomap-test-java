package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.text.Text;

/** A pending provision cycle as the provision team keeps it. */
public final class PendingProvisionCycle {
    private final String code;
    private final String title;
    private final String region;
    private final double fxRate;
    private final double approvalLimit;
    private final String reviewer;
    private PendingProvisionCycleStatus status;

    public PendingProvisionCycle(
            String code,
            String title,
            String region,
            double fxRate,
            double approvalLimit,
            String reviewer,
            PendingProvisionCycleStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.fxRate = fxRate;
        this.approvalLimit = approvalLimit;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public PendingProvisionCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PendingProvisionCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingProvisionCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PendingProvisionCycleStatus.REVOKED;
            }
            case REVOKED -> {
                return next == PendingProvisionCycleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingProvisionCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending provision cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round((fxRate + approvalLimit) * 100.0) / 100.0;
    }

    public PendingProvisionCycle copy() {
        return new PendingProvisionCycle(code, title, region, fxRate, approvalLimit, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
