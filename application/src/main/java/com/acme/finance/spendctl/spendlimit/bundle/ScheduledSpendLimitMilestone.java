package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.text.Text;

/** A scheduled spend limit milestone as the spend limit team keeps it. */
public final class ScheduledSpendLimitMilestone {
    private final String code;
    private final String name;
    private final String segment;
    private final int quantity;
    private int updatedAt;
    private final double threshold;
    private final double budget;
    private final double margin;
    private final String region;
    private final String unit;
    private ScheduledSpendLimitMilestoneStatus status;

    public ScheduledSpendLimitMilestone(
            String code,
            String name,
            String segment,
            int quantity,
            int updatedAt,
            double threshold,
            double budget,
            double margin,
            String region,
            String unit,
            ScheduledSpendLimitMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.quantity = quantity;
        this.updatedAt = updatedAt;
        this.threshold = threshold;
        this.budget = budget;
        this.margin = margin;
        this.region = region;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getBudget() {
        return budget;
    }

    public double getMargin() {
        return margin;
    }

    public String getRegion() {
        return region;
    }

    public String getUnit() {
        return unit;
    }

    public ScheduledSpendLimitMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledSpendLimitMilestoneStatus status) {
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

    public boolean canMoveTo(ScheduledSpendLimitMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ScheduledSpendLimitMilestoneStatus.ACTIVE || next == ScheduledSpendLimitMilestoneStatus.CLOSED;
            }
            case PENDING -> {
                return next == ScheduledSpendLimitMilestoneStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == ScheduledSpendLimitMilestoneStatus.SUSPENDED || next == ScheduledSpendLimitMilestoneStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == ScheduledSpendLimitMilestoneStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledSpendLimitMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled spend limit milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round((budget + (double) updatedAt) * 100.0) / 100.0;
    }

    public ScheduledSpendLimitMilestone copy() {
        return new ScheduledSpendLimitMilestone(
                code,
                name,
                segment,
                quantity,
                updatedAt,
                threshold,
                budget,
                margin,
                region,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
