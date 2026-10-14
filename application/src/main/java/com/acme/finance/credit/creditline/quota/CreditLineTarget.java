package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;

/** One credit line target, with what the planners need to act on it. */
public final class CreditLineTarget {
    private final String code;
    private String title;
    private String channel;
    private String contactEmail;
    private final String segment;
    private final double approvalLimit;
    private final double score;
    private final boolean archived;
    private CreditLineTargetStatus status;

    public CreditLineTarget(
            String code,
            String title,
            String channel,
            String contactEmail,
            String segment,
            double approvalLimit,
            double score,
            boolean archived,
            CreditLineTargetStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.contactEmail = contactEmail;
        this.segment = segment;
        this.approvalLimit = approvalLimit;
        this.score = score;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getSegment() {
        return segment;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getScore() {
        return score;
    }

    public boolean isArchived() {
        return archived;
    }

    public CreditLineTargetStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineTargetStatus status) {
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

    public boolean canMoveTo(CreditLineTargetStatus next) {
        switch (status) {
            case NEW -> {
                return next == CreditLineTargetStatus.QUEUED;
            }
            case QUEUED -> {
                return next == CreditLineTargetStatus.RUNNING || next == CreditLineTargetStatus.FAILED;
            }
            case RUNNING -> {
                return next == CreditLineTargetStatus.DONE || next == CreditLineTargetStatus.FAILED;
            }
            case DONE -> {
                return next == CreditLineTargetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveValue() {
        return Math.round(score * approvalLimit * 100.0) / 100.0;
    }

    public CreditLineTarget copy() {
        return new CreditLineTarget(
                code,
                title,
                channel,
                contactEmail,
                segment,
                approvalLimit,
                score,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
