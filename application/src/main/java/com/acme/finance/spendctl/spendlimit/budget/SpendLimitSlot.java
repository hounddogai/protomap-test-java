package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.text.Text;

/** One spend limit slot, with what the planners need to act on it. */
public final class SpendLimitSlot {
    private String code;
    private String label;
    private int createdAt;
    private final String channel;
    private final boolean approved;
    private final String segment;
    private final int retries;
    private final double budget;
    private SpendLimitSlotStatus status;

    public SpendLimitSlot(
            String code,
            String label,
            int createdAt,
            String channel,
            boolean approved,
            String segment,
            int retries,
            double budget,
            SpendLimitSlotStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.channel = channel;
        this.approved = approved;
        this.segment = segment;
        this.retries = retries;
        this.budget = budget;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSegment() {
        return segment;
    }

    public int getRetries() {
        return retries;
    }

    public double getBudget() {
        return budget;
    }

    public SpendLimitSlotStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitSlotStatus status) {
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

    public boolean canMoveTo(SpendLimitSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SpendLimitSlotStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == SpendLimitSlotStatus.COMPLETED || next == SpendLimitSlotStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == SpendLimitSlotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedExposure() {
        return Math.round(((double) createdAt - budget) * 100.0) / 100.0;
    }

    public SpendLimitSlot copy() {
        return new SpendLimitSlot(code, label, createdAt, channel, approved, segment, retries, budget, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
