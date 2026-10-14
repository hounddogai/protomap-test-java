package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.text.Text;

/** One pool milestone, with what the planners need to act on it. */
public final class PoolMilestone {
    private final String code;
    private final String name;
    private final double cost;
    private final int limit;
    private final int tenorDays;
    private final double score;
    private final String locale;
    private final double minimum;
    private final int durationMinutes;
    private final String region;
    private int startsAt;
    private PoolMilestoneStatus status;

    public PoolMilestone(
            String code,
            String name,
            double cost,
            int limit,
            int tenorDays,
            double score,
            String locale,
            double minimum,
            int durationMinutes,
            String region,
            int startsAt,
            PoolMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.limit = limit;
        this.tenorDays = tenorDays;
        this.score = score;
        this.locale = locale;
        this.minimum = minimum;
        this.durationMinutes = durationMinutes;
        this.region = region;
        this.startsAt = startsAt;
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

    public int getLimit() {
        return limit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getScore() {
        return score;
    }

    public String getLocale() {
        return locale;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getRegion() {
        return region;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public PoolMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PoolMilestoneStatus status) {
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

    public boolean canMoveTo(PoolMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PoolMilestoneStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PoolMilestoneStatus.REOPENED || next == PoolMilestoneStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PoolMilestoneStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PoolMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pool milestone", code);
    }

    public double netValue() {
        return Math.round((double) limit * (double) durationMinutes * 100.0) / 100.0;
    }

    public PoolMilestone copy() {
        return new PoolMilestone(
                code,
                name,
                cost,
                limit,
                tenorDays,
                score,
                locale,
                minimum,
                durationMinutes,
                region,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
