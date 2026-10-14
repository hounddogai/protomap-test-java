package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.text.Text;

/** The record of a period close claim and its current status. */
public final class PeriodCloseClaim {
    private final String code;
    private final String name;
    private int expiresAt;
    private final int windowDays;
    private final double floorValue;
    private final int priority;
    private final double amount;
    private final double rate;
    private final String channel;
    private PeriodCloseClaimStatus status;

    public PeriodCloseClaim(
            String code,
            String name,
            int expiresAt,
            int windowDays,
            double floorValue,
            int priority,
            double amount,
            double rate,
            String channel,
            PeriodCloseClaimStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.windowDays = windowDays;
        this.floorValue = floorValue;
        this.priority = priority;
        this.amount = amount;
        this.rate = rate;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getPriority() {
        return priority;
    }

    public double getAmount() {
        return amount;
    }

    public double getRate() {
        return rate;
    }

    public String getChannel() {
        return channel;
    }

    public PeriodCloseClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseClaimStatus status) {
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

    public boolean canMoveTo(PeriodCloseClaimStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PeriodCloseClaimStatus.WARMING;
            }
            case WARMING -> {
                return next == PeriodCloseClaimStatus.READY;
            }
            case READY -> {
                return next == PeriodCloseClaimStatus.DRAINING;
            }
            case DRAINING -> {
                return next == PeriodCloseClaimStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round((amount + (double) priority) * 100.0) / 100.0;
    }

    public PeriodCloseClaim copy() {
        return new PeriodCloseClaim(
                code,
                name,
                expiresAt,
                windowDays,
                floorValue,
                priority,
                amount,
                rate,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
