package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.text.Text;

/** One spend limit profile, with what the planners need to act on it. */
public final class SpendLimitProfile {
    private final String code;
    private final String name;
    private final String timezone;
    private final double cost;
    private final boolean visible;
    private final int attempts;
    private int startsAt;
    private final String unit;
    private final String reviewer;
    private SpendLimitProfileStatus status;

    public SpendLimitProfile(
            String code,
            String name,
            String timezone,
            double cost,
            boolean visible,
            int attempts,
            int startsAt,
            String unit,
            String reviewer,
            SpendLimitProfileStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.cost = cost;
        this.visible = visible;
        this.attempts = attempts;
        this.startsAt = startsAt;
        this.unit = unit;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getCost() {
        return cost;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getUnit() {
        return unit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public SpendLimitProfileStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitProfileStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SpendLimitProfileStatus.REJECTED;
            }
            case APPROVED -> {
                return next == SpendLimitProfileStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "spend limit profile", code);
    }

    public double netTotal() {
        return Math.round(((double) startsAt - cost) * 100.0) / 100.0;
    }

    public SpendLimitProfile copy() {
        return new SpendLimitProfile(code, name, timezone, cost, visible, attempts, startsAt, unit, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
