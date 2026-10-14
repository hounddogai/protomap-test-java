package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.text.Text;

/** One sweep claim, with what the planners need to act on it. */
public final class SweepClaim {
    private final String code;
    private final String name;
    private final double ceiling;
    private final String glAccount;
    private String channel;
    private final String counterparty;
    private int limit;
    private SweepClaimStatus status;

    public SweepClaim(
            String code,
            String name,
            double ceiling,
            String glAccount,
            String channel,
            String counterparty,
            int limit,
            SweepClaimStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.glAccount = glAccount;
        this.channel = channel;
        this.counterparty = counterparty;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public SweepClaimStatus getStatus() {
        return status;
    }

    public void setStatus(SweepClaimStatus status) {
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

    public boolean canMoveTo(SweepClaimStatus next) {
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
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == SweepClaimStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SweepClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netValue() {
        return Math.round(((double) limit + ceiling) * 100.0) / 100.0;
    }

    public SweepClaim copy() {
        return new SweepClaim(code, name, ceiling, glAccount, channel, counterparty, limit, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
