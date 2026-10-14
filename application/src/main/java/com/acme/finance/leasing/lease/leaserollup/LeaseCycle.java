package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.text.Text;

/** A lease cycle as the lease team keeps it. */
public final class LeaseCycle {
    private final String code;
    private final String name;
    private final double principal;
    private final int attempts;
    private final String reviewer;
    private final String channel;
    private final int sequence;
    private LeaseCycleStatus status;

    public LeaseCycle(
            String code,
            String name,
            double principal,
            int attempts,
            String reviewer,
            String channel,
            int sequence,
            LeaseCycleStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.attempts = attempts;
        this.reviewer = reviewer;
        this.channel = channel;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getChannel() {
        return channel;
    }

    public int getSequence() {
        return sequence;
    }

    public LeaseCycleStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LeaseCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LeaseCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveValue() {
        return Math.round(principal * (double) attempts * 100.0) / 100.0;
    }

    public LeaseCycle copy() {
        return new LeaseCycle(code, name, principal, attempts, reviewer, channel, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
