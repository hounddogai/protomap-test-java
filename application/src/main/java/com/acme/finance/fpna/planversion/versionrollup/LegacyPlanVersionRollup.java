package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.text.Text;

/** A legacy plan version rollup. Its code is unique within a tenant. */
public final class LegacyPlanVersionRollup {
    private final String code;
    private final String name;
    private double cost;
    private String title;
    private String channel;
    private final double ceiling;
    private final String region;
    private int endsAt;
    private final String reviewer;
    private LegacyPlanVersionRollupStatus status;

    public LegacyPlanVersionRollup(
            String code,
            String name,
            double cost,
            String title,
            String channel,
            double ceiling,
            String region,
            int endsAt,
            String reviewer,
            LegacyPlanVersionRollupStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.title = title;
        this.channel = channel;
        this.ceiling = ceiling;
        this.region = region;
        this.endsAt = endsAt;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getRegion() {
        return region;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public LegacyPlanVersionRollupStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPlanVersionRollupStatus status) {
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

    public boolean canMoveTo(LegacyPlanVersionRollupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LegacyPlanVersionRollupStatus.IN_REVIEW || next == LegacyPlanVersionRollupStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == LegacyPlanVersionRollupStatus.REOPENED || next == LegacyPlanVersionRollupStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == LegacyPlanVersionRollupStatus.REOPENED || next == LegacyPlanVersionRollupStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == LegacyPlanVersionRollupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LegacyPlanVersionRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy plan version rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveValue() {
        return Math.round((cost + ceiling) * 100.0) / 100.0;
    }

    public LegacyPlanVersionRollup copy() {
        return new LegacyPlanVersionRollup(code, name, cost, title, channel, ceiling, region, endsAt, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
