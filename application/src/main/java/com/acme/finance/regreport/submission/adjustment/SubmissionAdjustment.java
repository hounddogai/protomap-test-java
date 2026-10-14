package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.text.Text;

/** A submission adjustment as the submission team keeps it. */
public final class SubmissionAdjustment {
    private final String code;
    private final String label;
    private final String country;
    private final String externalRef;
    private int expiresAt;
    private final String reviewer;
    private final boolean active;
    private final double approvalLimit;
    private final String timezone;
    private final String counterparty;
    private SubmissionAdjustmentStatus status;

    public SubmissionAdjustment(
            String code,
            String label,
            String country,
            String externalRef,
            int expiresAt,
            String reviewer,
            boolean active,
            double approvalLimit,
            String timezone,
            String counterparty,
            SubmissionAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.externalRef = externalRef;
        this.expiresAt = expiresAt;
        this.reviewer = reviewer;
        this.active = active;
        this.approvalLimit = approvalLimit;
        this.timezone = timezone;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCountry() {
        return country;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isActive() {
        return active;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public SubmissionAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionAdjustmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == SubmissionAdjustmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) expiresAt - approvalLimit) * 100.0) / 100.0;
    }

    public SubmissionAdjustment copy() {
        return new SubmissionAdjustment(
                code,
                label,
                country,
                externalRef,
                expiresAt,
                reviewer,
                active,
                approvalLimit,
                timezone,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
