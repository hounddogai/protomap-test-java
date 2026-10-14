package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.text.Text;

/** A distribution override as the distribution team keeps it. */
public final class DistributionOverride {
    private String code;
    private final String name;
    private String channel;
    private final double budget;
    private String timezone;
    private final String ownerId;
    private DistributionOverrideStatus status;

    public DistributionOverride(
            String code,
            String name,
            String channel,
            double budget,
            String timezone,
            String ownerId,
            DistributionOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.budget = budget;
        this.timezone = timezone;
        this.ownerId = ownerId;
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getBudget() {
        return budget;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public DistributionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionOverrideStatus status) {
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

    public boolean canMoveTo(DistributionOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DistributionOverrideStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DistributionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return budget;
    }

    public DistributionOverride copy() {
        return new DistributionOverride(code, name, channel, budget, timezone, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
