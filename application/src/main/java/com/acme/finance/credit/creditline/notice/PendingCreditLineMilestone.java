package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.text.Text;

/** One pending credit line milestone, with what the planners need to act on it. */
public final class PendingCreditLineMilestone {
    private final String code;
    private String title;
    private int valueDate;
    private int expiresAt;
    private int createdAt;
    private final String phone;
    private final int startsAt;
    private final int windowDays;
    private final double approvalLimit;
    private final int graceDays;
    private PendingCreditLineMilestoneStatus status;

    public PendingCreditLineMilestone(
            String code,
            String title,
            int valueDate,
            int expiresAt,
            int createdAt,
            String phone,
            int startsAt,
            int windowDays,
            double approvalLimit,
            int graceDays,
            PendingCreditLineMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.phone = phone;
        this.startsAt = startsAt;
        this.windowDays = windowDays;
        this.approvalLimit = approvalLimit;
        this.graceDays = graceDays;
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

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getPhone() {
        return phone;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public PendingCreditLineMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCreditLineMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingCreditLineMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PendingCreditLineMilestoneStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == PendingCreditLineMilestoneStatus.ACTIVE || next == PendingCreditLineMilestoneStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == PendingCreditLineMilestoneStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == PendingCreditLineMilestoneStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PendingCreditLineMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending credit line milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending credit line milestone", code);
    }

    public double projectedVolume() {
        return Math.round(((double) createdAt - (double) expiresAt) * 100.0) / 100.0;
    }

    public PendingCreditLineMilestone copy() {
        return new PendingCreditLineMilestone(
                code,
                title,
                valueDate,
                expiresAt,
                createdAt,
                phone,
                startsAt,
                windowDays,
                approvalLimit,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
