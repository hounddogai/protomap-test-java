package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.text.Text;

/** One rolling spend limit review, with what the planners need to act on it. */
public final class RollingSpendLimitReview {
    private final String code;
    private final String label;
    private final int priority;
    private final int batchSize;
    private final int sequence;
    private int updatedAt;
    private final int durationMinutes;
    private final double score;
    private final int startsAt;
    private final boolean pinned;
    private final String fiscalPeriod;
    private RollingSpendLimitReviewStatus status;

    public RollingSpendLimitReview(
            String code,
            String label,
            int priority,
            int batchSize,
            int sequence,
            int updatedAt,
            int durationMinutes,
            double score,
            int startsAt,
            boolean pinned,
            String fiscalPeriod,
            RollingSpendLimitReviewStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.batchSize = batchSize;
        this.sequence = sequence;
        this.updatedAt = updatedAt;
        this.durationMinutes = durationMinutes;
        this.score = score;
        this.startsAt = startsAt;
        this.pinned = pinned;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getSequence() {
        return sequence;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getScore() {
        return score;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public RollingSpendLimitReviewStatus getStatus() {
        return status;
    }

    public void setStatus(RollingSpendLimitReviewStatus status) {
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

    public boolean canMoveTo(RollingSpendLimitReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RollingSpendLimitReviewStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == RollingSpendLimitReviewStatus.COMPLETED || next == RollingSpendLimitReviewStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingSpendLimitReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling spend limit review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) updatedAt + (double) priority) * 100.0) / 100.0;
    }

    public RollingSpendLimitReview copy() {
        return new RollingSpendLimitReview(
                code,
                label,
                priority,
                batchSize,
                sequence,
                updatedAt,
                durationMinutes,
                score,
                startsAt,
                pinned,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
