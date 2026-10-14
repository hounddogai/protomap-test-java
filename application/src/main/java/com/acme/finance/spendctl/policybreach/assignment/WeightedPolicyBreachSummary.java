package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.text.Text;

/** One weighted policy breach summary, with what the planners need to act on it. */
public final class WeightedPolicyBreachSummary {
    private final String code;
    private final String title;
    private final int priority;
    private final boolean pinned;
    private final String summary;
    private final String checksum;
    private final double floorValue;
    private final int batchSize;
    private final double score;
    private final double discount;
    private WeightedPolicyBreachSummaryStatus status;

    public WeightedPolicyBreachSummary(
            String code,
            String title,
            int priority,
            boolean pinned,
            String summary,
            String checksum,
            double floorValue,
            int batchSize,
            double score,
            double discount,
            WeightedPolicyBreachSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.pinned = pinned;
        this.summary = summary;
        this.checksum = checksum;
        this.floorValue = floorValue;
        this.batchSize = batchSize;
        this.score = score;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSummary() {
        return summary;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getScore() {
        return score;
    }

    public double getDiscount() {
        return discount;
    }

    public WeightedPolicyBreachSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPolicyBreachSummaryStatus status) {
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

    public boolean canMoveTo(WeightedPolicyBreachSummaryStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedPolicyBreachSummaryStatus.QUEUED || next == WeightedPolicyBreachSummaryStatus.FAILED;
            }
            case QUEUED -> {
                return next == WeightedPolicyBreachSummaryStatus.DONE || next == WeightedPolicyBreachSummaryStatus.FAILED;
            }
            case RUNNING -> {
                return next == WeightedPolicyBreachSummaryStatus.DONE || next == WeightedPolicyBreachSummaryStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedPolicyBreachSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted policy breach summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedTotal() {
        return Math.round(((double) priority + discount) * 100.0) / 100.0;
    }

    public WeightedPolicyBreachSummary copy() {
        return new WeightedPolicyBreachSummary(
                code,
                title,
                priority,
                pinned,
                summary,
                checksum,
                floorValue,
                batchSize,
                score,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
