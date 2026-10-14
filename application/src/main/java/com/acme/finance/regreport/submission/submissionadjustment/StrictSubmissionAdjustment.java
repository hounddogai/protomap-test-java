package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.text.Text;

/** One strict submission adjustment, with what the planners need to act on it. */
public final class StrictSubmissionAdjustment {
    private String code;
    private final String label;
    private final int limit;
    private String channel;
    private int createdAt;
    private final double taxRate;
    private final int priority;
    private final int attempts;
    private final int quantity;
    private final String reviewer;
    private StrictSubmissionAdjustmentStatus status;

    public StrictSubmissionAdjustment(
            String code,
            String label,
            int limit,
            String channel,
            int createdAt,
            double taxRate,
            int priority,
            int attempts,
            int quantity,
            String reviewer,
            StrictSubmissionAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.channel = channel;
        this.createdAt = createdAt;
        this.taxRate = taxRate;
        this.priority = priority;
        this.attempts = attempts;
        this.quantity = quantity;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getLimit() {
        return limit;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getPriority() {
        return priority;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public StrictSubmissionAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(StrictSubmissionAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictSubmissionAdjustmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == StrictSubmissionAdjustmentStatus.PUBLISHED || next == StrictSubmissionAdjustmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == StrictSubmissionAdjustmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictSubmissionAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict submission adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) attempts - (double) quantity) * 100.0) / 100.0;
    }

    public StrictSubmissionAdjustment copy() {
        return new StrictSubmissionAdjustment(
                code,
                label,
                limit,
                channel,
                createdAt,
                taxRate,
                priority,
                attempts,
                quantity,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
