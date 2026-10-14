package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.text.Text;

/** The record of a approval chain review and its current status. */
public final class ApprovalChainReview {
    private final String code;
    private final String title;
    private int revision;
    private final String phone;
    private final String entityCode;
    private final String segment;
    private final String reviewer;
    private ApprovalChainReviewStatus status;

    public ApprovalChainReview(
            String code,
            String title,
            int revision,
            String phone,
            String entityCode,
            String segment,
            String reviewer,
            ApprovalChainReviewStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.phone = phone;
        this.entityCode = entityCode;
        this.segment = segment;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getPhone() {
        return phone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSegment() {
        return segment;
    }

    public String getReviewer() {
        return reviewer;
    }

    public ApprovalChainReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainReviewStatus status) {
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

    public boolean canMoveTo(ApprovalChainReviewStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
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
                return next == ApprovalChainReviewStatus.DONE || next == ApprovalChainReviewStatus.FAILED;
            }
            case DONE -> {
                return next == ApprovalChainReviewStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public ApprovalChainReview copy() {
        return new ApprovalChainReview(code, title, revision, phone, entityCode, segment, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
