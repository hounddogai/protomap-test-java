package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity rule and its current status. */
public final class LiquidityRule {
    private final String code;
    private final String label;
    private final int quantity;
    private final String source;
    private final String reviewer;
    private LiquidityRuleStatus status;

    public LiquidityRule(
            String code,
            String label,
            int quantity,
            String source,
            String reviewer,
            LiquidityRuleStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.source = source;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public String getReviewer() {
        return reviewer;
    }

    public LiquidityRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityRuleStatus status) {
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

    public boolean canMoveTo(LiquidityRuleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == LiquidityRuleStatus.ACTIVE;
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
                return next == LiquidityRuleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public LiquidityRule copy() {
        return new LiquidityRule(code, label, quantity, source, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
