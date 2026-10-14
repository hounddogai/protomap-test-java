package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.text.Text;

/** One liquidity allocation, with what the planners need to act on it. */
public final class LiquidityAllocation {
    private String code;
    private final String name;
    private final String locale;
    private String channel;
    private final double amount;
    private int expiresAt;
    private LiquidityAllocationStatus status;

    public LiquidityAllocation(
            String code,
            String name,
            String locale,
            String channel,
            double amount,
            int expiresAt,
            LiquidityAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.channel = channel;
        this.amount = amount;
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

    public String getLocale() {
        return locale;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getAmount() {
        return amount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public LiquidityAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == LiquidityAllocationStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == LiquidityAllocationStatus.COMPLETED || next == LiquidityAllocationStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == LiquidityAllocationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round((double) expiresAt * amount * 100.0) / 100.0;
    }

    public LiquidityAllocation copy() {
        return new LiquidityAllocation(code, name, locale, channel, amount, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
