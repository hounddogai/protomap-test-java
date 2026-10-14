package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.text.Text;

/** A liquidity override as the liquidity team keeps it. */
public final class LiquidityOverride {
    private String code;
    private String title;
    private String counterparty;
    private final double budget;
    private final int graceDays;
    private LiquidityOverrideStatus status;

    public LiquidityOverride(
            String code,
            String title,
            String counterparty,
            double budget,
            int graceDays,
            LiquidityOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.budget = budget;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getBudget() {
        return budget;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public LiquidityOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityOverrideStatus status) {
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

    public boolean canMoveTo(LiquidityOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LiquidityOverrideStatus.REVOKED || next == LiquidityOverrideStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == LiquidityOverrideStatus.REVOKED || next == LiquidityOverrideStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LiquidityOverrideStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "liquidity override", code);
    }

    public double effectiveExposure() {
        return Math.round((budget - (double) graceDays) * 100.0) / 100.0;
    }

    public LiquidityOverride copy() {
        return new LiquidityOverride(code, title, counterparty, budget, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
