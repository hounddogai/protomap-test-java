package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.text.Text;

/** One nav policy, with what the planners need to act on it. */
public final class NavPolicy {
    private final String code;
    private final String name;
    private final String channel;
    private final int limit;
    private final int retries;
    private final double maximum;
    private final double ceiling;
    private NavPolicyStatus status;

    public NavPolicy(
            String code,
            String name,
            String channel,
            int limit,
            int retries,
            double maximum,
            double ceiling,
            NavPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.limit = limit;
        this.retries = retries;
        this.maximum = maximum;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChannel() {
        return channel;
    }

    public int getLimit() {
        return limit;
    }

    public int getRetries() {
        return retries;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public NavPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(NavPolicyStatus status) {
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

    public boolean canMoveTo(NavPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == NavPolicyStatus.REJECTED || next == NavPolicyStatus.WITHDRAWN;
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

    public void moveTo(NavPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netValue() {
        return Math.round((double) limit * maximum * 100.0) / 100.0;
    }

    public NavPolicy copy() {
        return new NavPolicy(code, name, channel, limit, retries, maximum, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
