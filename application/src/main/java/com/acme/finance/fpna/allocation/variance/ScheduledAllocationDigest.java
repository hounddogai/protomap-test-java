package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.text.Text;

/** A scheduled allocation digest. Its code is unique within a tenant. */
public final class ScheduledAllocationDigest {
    private final String code;
    private final String name;
    private final String summary;
    private final int limit;
    private final int sequence;
    private int expiresAt;
    private final int startsAt;
    private final int priority;
    private final double amount;
    private final int capacity;
    private ScheduledAllocationDigestStatus status;

    public ScheduledAllocationDigest(
            String code,
            String name,
            String summary,
            int limit,
            int sequence,
            int expiresAt,
            int startsAt,
            int priority,
            double amount,
            int capacity,
            ScheduledAllocationDigestStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.limit = limit;
        this.sequence = sequence;
        this.expiresAt = expiresAt;
        this.startsAt = startsAt;
        this.priority = priority;
        this.amount = amount;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public int getLimit() {
        return limit;
    }

    public int getSequence() {
        return sequence;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getPriority() {
        return priority;
    }

    public double getAmount() {
        return amount;
    }

    public int getCapacity() {
        return capacity;
    }

    public ScheduledAllocationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledAllocationDigestStatus status) {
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

    public boolean canMoveTo(ScheduledAllocationDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ScheduledAllocationDigestStatus.PENDING || next == ScheduledAllocationDigestStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledAllocationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled allocation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scheduled allocation digest", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) priority - (double) limit) * 100.0) / 100.0;
    }

    public ScheduledAllocationDigest copy() {
        return new ScheduledAllocationDigest(
                code,
                name,
                summary,
                limit,
                sequence,
                expiresAt,
                startsAt,
                priority,
                amount,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
