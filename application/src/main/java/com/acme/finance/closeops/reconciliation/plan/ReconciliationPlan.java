package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.text.Text;

/** One reconciliation plan, with what the planners need to act on it. */
public final class ReconciliationPlan {
    private final String code;
    private String name;
    private final boolean visible;
    private String channel;
    private final double weight;
    private final String country;
    private final double approvalLimit;
    private final String reviewer;
    private int startsAt;
    private final boolean pinned;
    private final int windowDays;
    private ReconciliationPlanStatus status;

    public ReconciliationPlan(
            String code,
            String name,
            boolean visible,
            String channel,
            double weight,
            String country,
            double approvalLimit,
            String reviewer,
            int startsAt,
            boolean pinned,
            int windowDays,
            ReconciliationPlanStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.channel = channel;
        this.weight = weight;
        this.country = country;
        this.approvalLimit = approvalLimit;
        this.reviewer = reviewer;
        this.startsAt = startsAt;
        this.pinned = pinned;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getWeight() {
        return weight;
    }

    public String getCountry() {
        return country;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public ReconciliationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationPlanStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ReconciliationPlanStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ReconciliationPlanStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) windowDays + weight) * 100.0) / 100.0;
    }

    public ReconciliationPlan copy() {
        return new ReconciliationPlan(
                code,
                name,
                visible,
                channel,
                weight,
                country,
                approvalLimit,
                reviewer,
                startsAt,
                pinned,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
