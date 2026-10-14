package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.text.Text;

/** One pending period close claim, with what the planners need to act on it. */
public final class PendingPeriodCloseClaim {
    private final String code;
    private final String title;
    private final double exposure;
    private final String reviewer;
    private final String entityCode;
    private final String notes;
    private final double approvalLimit;
    private PendingPeriodCloseClaimStatus status;

    public PendingPeriodCloseClaim(
            String code,
            String title,
            double exposure,
            String reviewer,
            String entityCode,
            String notes,
            double approvalLimit,
            PendingPeriodCloseClaimStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.reviewer = reviewer;
        this.entityCode = entityCode;
        this.notes = notes;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getExposure() {
        return exposure;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getNotes() {
        return notes;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PendingPeriodCloseClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PendingPeriodCloseClaimStatus status) {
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

    public boolean canMoveTo(PendingPeriodCloseClaimStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingPeriodCloseClaimStatus.STOPPED;
            }
            case WARMING -> {
                return next == PendingPeriodCloseClaimStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PendingPeriodCloseClaimStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingPeriodCloseClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending period close claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((exposure - approvalLimit) * 100.0) / 100.0;
    }

    public PendingPeriodCloseClaim copy() {
        return new PendingPeriodCloseClaim(code, title, exposure, reviewer, entityCode, notes, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
