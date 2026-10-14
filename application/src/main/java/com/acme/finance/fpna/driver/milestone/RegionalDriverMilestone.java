package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One regional driver milestone, with what the planners need to act on it. */
public final class RegionalDriverMilestone {
    private String code;
    private final String name;
    private final String ownerId;
    private final String glAccount;
    private final int quantity;
    private final double discount;
    private final String description;
    private final String channel;
    private double budget;
    private final String summary;
    private final Map<String, String> attributes;
    private RegionalDriverMilestoneStatus status;

    public RegionalDriverMilestone(
            String code,
            String name,
            String ownerId,
            String glAccount,
            int quantity,
            double discount,
            String description,
            String channel,
            double budget,
            String summary,
            Map<String, String> attributes,
            RegionalDriverMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.glAccount = glAccount;
        this.quantity = quantity;
        this.discount = discount;
        this.description = description;
        this.channel = channel;
        this.budget = budget;
        this.summary = summary;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getDiscount() {
        return discount;
    }

    public String getDescription() {
        return description;
    }

    public String getChannel() {
        return channel;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getSummary() {
        return summary;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public RegionalDriverMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalDriverMilestoneStatus status) {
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

    public boolean canMoveTo(RegionalDriverMilestoneStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RegionalDriverMilestoneStatus.READY || next == RegionalDriverMilestoneStatus.STOPPED;
            }
            case READY -> {
                return next == RegionalDriverMilestoneStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalDriverMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional driver milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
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

    public double effectiveTotal() {
        return Math.round(budget * discount * 100.0) / 100.0;
    }

    public RegionalDriverMilestone copy() {
        return new RegionalDriverMilestone(
                code,
                name,
                ownerId,
                glAccount,
                quantity,
                discount,
                description,
                channel,
                budget,
                summary,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
