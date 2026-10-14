package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a legacy plan version notice and its current status. */
public final class LegacyPlanVersionNotice {
    private final String code;
    private final String title;
    private final String phone;
    private final double ratio;
    private final int capacity;
    private final String reviewer;
    private int updatedAt;
    private final int sequence;
    private LegacyPlanVersionNoticeStatus status;

    public LegacyPlanVersionNotice(
            String code,
            String title,
            String phone,
            double ratio,
            int capacity,
            String reviewer,
            int updatedAt,
            int sequence,
            LegacyPlanVersionNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.ratio = ratio;
        this.capacity = capacity;
        this.reviewer = reviewer;
        this.updatedAt = updatedAt;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public double getRatio() {
        return ratio;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getSequence() {
        return sequence;
    }

    public LegacyPlanVersionNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPlanVersionNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyPlanVersionNoticeStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LegacyPlanVersionNoticeStatus.IN_PROGRESS || next == LegacyPlanVersionNoticeStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == LegacyPlanVersionNoticeStatus.IN_PROGRESS || next == LegacyPlanVersionNoticeStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == LegacyPlanVersionNoticeStatus.COMPLETED || next == LegacyPlanVersionNoticeStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == LegacyPlanVersionNoticeStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LegacyPlanVersionNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy plan version notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy plan version notice", code);
    }

    public double projectedValue() {
        return Math.round(((double) sequence - (double) updatedAt) * 100.0) / 100.0;
    }

    public LegacyPlanVersionNotice copy() {
        return new LegacyPlanVersionNotice(code, title, phone, ratio, capacity, reviewer, updatedAt, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
