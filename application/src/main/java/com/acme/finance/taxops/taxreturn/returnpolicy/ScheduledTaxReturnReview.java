package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.text.Text;

/** A scheduled tax return review as the tax return team keeps it. */
public final class ScheduledTaxReturnReview {
    private final String code;
    private final String title;
    private int updatedAt;
    private final int batchSize;
    private final String label;
    private ScheduledTaxReturnReviewStatus status;

    public ScheduledTaxReturnReview(
            String code,
            String title,
            int updatedAt,
            int batchSize,
            String label,
            ScheduledTaxReturnReviewStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.batchSize = batchSize;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLabel() {
        return label;
    }

    public ScheduledTaxReturnReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledTaxReturnReviewStatus status) {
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

    public boolean canMoveTo(ScheduledTaxReturnReviewStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledTaxReturnReviewStatus.IN_REVIEW || next == ScheduledTaxReturnReviewStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ScheduledTaxReturnReviewStatus.RESOLVED || next == ScheduledTaxReturnReviewStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ScheduledTaxReturnReviewStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledTaxReturnReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled tax return review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled tax return review", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) batchSize - (double) updatedAt) * 100.0) / 100.0;
    }

    public ScheduledTaxReturnReview copy() {
        return new ScheduledTaxReturnReview(code, title, updatedAt, batchSize, label, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
