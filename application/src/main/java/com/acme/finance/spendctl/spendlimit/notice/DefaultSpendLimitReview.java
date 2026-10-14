package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.text.Text;

/** The record of a default spend limit review and its current status. */
public final class DefaultSpendLimitReview {
    private final String code;
    private final String name;
    private final String ownerId;
    private final double ceiling;
    private int updatedAt;
    private final String segment;
    private final int batchSize;
    private int revision;
    private DefaultSpendLimitReviewStatus status;

    public DefaultSpendLimitReview(
            String code,
            String name,
            String ownerId,
            double ceiling,
            int updatedAt,
            String segment,
            int batchSize,
            int revision,
            DefaultSpendLimitReviewStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.ceiling = ceiling;
        this.updatedAt = updatedAt;
        this.segment = segment;
        this.batchSize = batchSize;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSegment() {
        return segment;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public DefaultSpendLimitReviewStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultSpendLimitReviewStatus status) {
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

    public boolean canMoveTo(DefaultSpendLimitReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DefaultSpendLimitReviewStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == DefaultSpendLimitReviewStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DefaultSpendLimitReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default spend limit review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) updatedAt - (double) revision) * 100.0) / 100.0;
    }

    public DefaultSpendLimitReview copy() {
        return new DefaultSpendLimitReview(
                code,
                name,
                ownerId,
                ceiling,
                updatedAt,
                segment,
                batchSize,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
