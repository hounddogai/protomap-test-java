package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.text.Text;

/** One nav budget, with what the planners need to act on it. */
public final class NavBudget {
    private String code;
    private final String title;
    private double floorValue;
    private final int graceDays;
    private final String channel;
    private int startsAt;
    private int endsAt;
    private final double cost;
    private final int attempts;
    private final double principal;
    private NavBudgetStatus status;

    public NavBudget(
            String code,
            String title,
            double floorValue,
            int graceDays,
            String channel,
            int startsAt,
            int endsAt,
            double cost,
            int attempts,
            double principal,
            NavBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.graceDays = graceDays;
        this.channel = channel;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.cost = cost;
        this.attempts = attempts;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getChannel() {
        return channel;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getCost() {
        return cost;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getPrincipal() {
        return principal;
    }

    public NavBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(NavBudgetStatus status) {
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

    public boolean canMoveTo(NavBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == NavBudgetStatus.READY || next == NavBudgetStatus.DRAINING;
            }
            case WARMING -> {
                return next == NavBudgetStatus.READY || next == NavBudgetStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == NavBudgetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(NavBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round((principal + (double) attempts) * 100.0) / 100.0;
    }

    public NavBudget copy() {
        return new NavBudget(
                code,
                title,
                floorValue,
                graceDays,
                channel,
                startsAt,
                endsAt,
                cost,
                attempts,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
