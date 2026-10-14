package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One default liquidity milestone, with what the planners need to act on it. */
public final class DefaultLiquidityMilestone {
    private final String code;
    private final String name;
    private int createdAt;
    private final Map<String, String> attributes;
    private final int startsAt;
    private final double cost;
    private final int bookingDate;
    private final double principal;
    private final double threshold;
    private final double budget;
    private final String description;
    private DefaultLiquidityMilestoneStatus status;

    public DefaultLiquidityMilestone(
            String code,
            String name,
            int createdAt,
            Map<String, String> attributes,
            int startsAt,
            double cost,
            int bookingDate,
            double principal,
            double threshold,
            double budget,
            String description,
            DefaultLiquidityMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.attributes = attributes;
        this.startsAt = startsAt;
        this.cost = cost;
        this.bookingDate = bookingDate;
        this.principal = principal;
        this.threshold = threshold;
        this.budget = budget;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public double getCost() {
        return cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getBudget() {
        return budget;
    }

    public String getDescription() {
        return description;
    }

    public DefaultLiquidityMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultLiquidityMilestoneStatus status) {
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

    public boolean canMoveTo(DefaultLiquidityMilestoneStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DefaultLiquidityMilestoneStatus.APPROVED || next == DefaultLiquidityMilestoneStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == DefaultLiquidityMilestoneStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == DefaultLiquidityMilestoneStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DefaultLiquidityMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default liquidity milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "default liquidity milestone", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedExposure() {
        return Math.round((principal - (double) bookingDate) * 100.0) / 100.0;
    }

    public DefaultLiquidityMilestone copy() {
        return new DefaultLiquidityMilestone(
                code,
                name,
                createdAt,
                attributes,
                startsAt,
                cost,
                bookingDate,
                principal,
                threshold,
                budget,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
