package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.text.Text;

/** One lenient period close rule, with what the planners need to act on it. */
public final class LenientPeriodCloseRule {
    private final String code;
    private final String name;
    private final int batchSize;
    private final int durationMinutes;
    private final String source;
    private final String currency;
    private final double principal;
    private final String category;
    private final String channel;
    private final String glAccount;
    private final double cost;
    private LenientPeriodCloseRuleStatus status;

    public LenientPeriodCloseRule(
            String code,
            String name,
            int batchSize,
            int durationMinutes,
            String source,
            String currency,
            double principal,
            String category,
            String channel,
            String glAccount,
            double cost,
            LenientPeriodCloseRuleStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.durationMinutes = durationMinutes;
        this.source = source;
        this.currency = currency;
        this.principal = principal;
        this.category = category;
        this.channel = channel;
        this.glAccount = glAccount;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSource() {
        return source;
    }

    public String getCurrency() {
        return currency;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCategory() {
        return category;
    }

    public String getChannel() {
        return channel;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCost() {
        return cost;
    }

    public LenientPeriodCloseRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientPeriodCloseRuleStatus status) {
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

    public boolean canMoveTo(LenientPeriodCloseRuleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == LenientPeriodCloseRuleStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == LenientPeriodCloseRuleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LenientPeriodCloseRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient period close rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) batchSize - (double) durationMinutes) * 100.0) / 100.0;
    }

    public LenientPeriodCloseRule copy() {
        return new LenientPeriodCloseRule(
                code,
                name,
                batchSize,
                durationMinutes,
                source,
                currency,
                principal,
                category,
                channel,
                glAccount,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
