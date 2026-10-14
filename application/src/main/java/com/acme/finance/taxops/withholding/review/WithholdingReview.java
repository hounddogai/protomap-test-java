package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.text.Text;

/** One withholding review, with what the planners need to act on it. */
public final class WithholdingReview {
    private final String code;
    private String label;
    private String ownerId;
    private int windowDays;
    private int createdAt;
    private String externalRef;
    private WithholdingReviewStatus status;

    public WithholdingReview(
            String code,
            String label,
            String ownerId,
            int windowDays,
            int createdAt,
            String externalRef,
            WithholdingReviewStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.windowDays = windowDays;
        this.createdAt = createdAt;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public WithholdingReviewStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingReviewStatus status) {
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

    public boolean canMoveTo(WithholdingReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WithholdingReviewStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == WithholdingReviewStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == WithholdingReviewStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round((double) windowDays * (double) createdAt * 100.0) / 100.0;
    }

    public WithholdingReview copy() {
        return new WithholdingReview(code, label, ownerId, windowDays, createdAt, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
