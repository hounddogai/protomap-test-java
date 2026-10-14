package com.acme.finance.cashmgmt.liquidity.budget;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity budget and its current status. */
public final class LiquidityBudget {
    private final String code;
    private String title;
    private final boolean archived;
    private String timezone;
    private final String source;
    private final double amount;
    private LiquidityBudgetStatus status;

    public LiquidityBudget(
            String code,
            String title,
            boolean archived,
            String timezone,
            String source,
            double amount,
            LiquidityBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.timezone = timezone;
        this.source = source;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getSource() {
        return source;
    }

    public double getAmount() {
        return amount;
    }

    public LiquidityBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityBudgetStatus status) {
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

    public boolean canMoveTo(LiquidityBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LiquidityBudgetStatus.GRANTED || next == LiquidityBudgetStatus.REVOKED;
            }
            case GRANTED -> {
                return next == LiquidityBudgetStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "liquidity budget", code);
    }

    public double measuredValue() {
        return amount;
    }

    public LiquidityBudget copy() {
        return new LiquidityBudget(code, title, archived, timezone, source, amount, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
