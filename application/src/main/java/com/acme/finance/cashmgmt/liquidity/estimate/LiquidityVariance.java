package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.text.Text;

/** One liquidity variance, with what the planners need to act on it. */
public final class LiquidityVariance {
    private final String code;
    private final String title;
    private final String channel;
    private final int tenorDays;
    private final String description;
    private final int graceDays;
    private LiquidityVarianceStatus status;

    public LiquidityVariance(
            String code,
            String title,
            String channel,
            int tenorDays,
            String description,
            int graceDays,
            LiquidityVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.tenorDays = tenorDays;
        this.description = description;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChannel() {
        return channel;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getDescription() {
        return description;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public LiquidityVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LiquidityVarianceStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LiquidityVarianceStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "liquidity variance", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) tenorDays + (double) graceDays) * 100.0) / 100.0;
    }

    public LiquidityVariance copy() {
        return new LiquidityVariance(code, title, channel, tenorDays, description, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
