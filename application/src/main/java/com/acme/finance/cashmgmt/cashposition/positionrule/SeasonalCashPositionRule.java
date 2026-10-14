package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.text.Text;

/** One seasonal cash position rule, with what the planners need to act on it. */
public final class SeasonalCashPositionRule {
    private final String code;
    private final String name;
    private final double score;
    private final double interestRate;
    private final int priority;
    private final String costCenter;
    private final double principal;
    private final String channel;
    private final int tenorDays;
    private final double taxRate;
    private final int quantity;
    private SeasonalCashPositionRuleStatus status;

    public SeasonalCashPositionRule(
            String code,
            String name,
            double score,
            double interestRate,
            int priority,
            String costCenter,
            double principal,
            String channel,
            int tenorDays,
            double taxRate,
            int quantity,
            SeasonalCashPositionRuleStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.interestRate = interestRate;
        this.priority = priority;
        this.costCenter = costCenter;
        this.principal = principal;
        this.channel = channel;
        this.tenorDays = tenorDays;
        this.taxRate = taxRate;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getPriority() {
        return priority;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getChannel() {
        return channel;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public SeasonalCashPositionRuleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCashPositionRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalCashPositionRuleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == SeasonalCashPositionRuleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCashPositionRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal cash position rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) tenorDays - taxRate) * 100.0) / 100.0;
    }

    public SeasonalCashPositionRule copy() {
        return new SeasonalCashPositionRule(
                code,
                name,
                score,
                interestRate,
                priority,
                costCenter,
                principal,
                channel,
                tenorDays,
                taxRate,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
