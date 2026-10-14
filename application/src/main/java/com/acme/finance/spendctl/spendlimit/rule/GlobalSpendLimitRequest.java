package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.text.Text;

/** The record of a global spend limit request and its current status. */
public final class GlobalSpendLimitRequest {
    private String code;
    private String name;
    private String channel;
    private final int priority;
    private final double rate;
    private final String description;
    private int expiresAt;
    private GlobalSpendLimitRequestStatus status;

    public GlobalSpendLimitRequest(
            String code,
            String name,
            String channel,
            int priority,
            double rate,
            String description,
            int expiresAt,
            GlobalSpendLimitRequestStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.priority = priority;
        this.rate = rate;
        this.description = description;
        this.expiresAt = expiresAt;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getPriority() {
        return priority;
    }

    public double getRate() {
        return rate;
    }

    public String getDescription() {
        return description;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public GlobalSpendLimitRequestStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSpendLimitRequestStatus status) {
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

    public boolean canMoveTo(GlobalSpendLimitRequestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == GlobalSpendLimitRequestStatus.DRAINING;
            }
            case WARMING -> {
                return next == GlobalSpendLimitRequestStatus.DRAINING || next == GlobalSpendLimitRequestStatus.STOPPED;
            }
            case READY -> {
                return next == GlobalSpendLimitRequestStatus.DRAINING || next == GlobalSpendLimitRequestStatus.STOPPED;
            }
            case DRAINING -> {
                return next == GlobalSpendLimitRequestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(GlobalSpendLimitRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global spend limit request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netVolume() {
        return Math.round((rate - (double) expiresAt) * 100.0) / 100.0;
    }

    public GlobalSpendLimitRequest copy() {
        return new GlobalSpendLimitRequest(code, name, channel, priority, rate, description, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
