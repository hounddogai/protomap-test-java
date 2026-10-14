package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.text.Text;

/** The record of a submission checkpoint and its current status. */
public final class SubmissionCheckpoint {
    private final String code;
    private final String title;
    private final String contactEmail;
    private final double approvalLimit;
    private final String ledgerCode;
    private final int quantity;
    private final String description;
    private final double budget;
    private final String region;
    private final boolean pinned;
    private SubmissionCheckpointStatus status;

    public SubmissionCheckpoint(
            String code,
            String title,
            String contactEmail,
            double approvalLimit,
            String ledgerCode,
            int quantity,
            String description,
            double budget,
            String region,
            boolean pinned,
            SubmissionCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.approvalLimit = approvalLimit;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.description = description;
        this.budget = budget;
        this.region = region;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDescription() {
        return description;
    }

    public double getBudget() {
        return budget;
    }

    public String getRegion() {
        return region;
    }

    public boolean isPinned() {
        return pinned;
    }

    public SubmissionCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionCheckpointStatus status) {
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

    public boolean canMoveTo(SubmissionCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SubmissionCheckpointStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == SubmissionCheckpointStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == SubmissionCheckpointStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == SubmissionCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedExposure() {
        return Math.round((approvalLimit - (double) quantity) * 100.0) / 100.0;
    }

    public SubmissionCheckpoint copy() {
        return new SubmissionCheckpoint(
                code,
                title,
                contactEmail,
                approvalLimit,
                ledgerCode,
                quantity,
                description,
                budget,
                region,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
