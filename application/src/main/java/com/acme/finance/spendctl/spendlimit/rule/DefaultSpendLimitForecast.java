package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.text.Text;

/** The record of a default spend limit forecast and its current status. */
public final class DefaultSpendLimitForecast {
    private final String code;
    private final String name;
    private final double taxRate;
    private int expiresAt;
    private final double interestRate;
    private String currency;
    private final int capacity;
    private final int priority;
    private int version;
    private final double minimum;
    private final double budget;
    private DefaultSpendLimitForecastStatus status;

    public DefaultSpendLimitForecast(
            String code,
            String name,
            double taxRate,
            int expiresAt,
            double interestRate,
            String currency,
            int capacity,
            int priority,
            int version,
            double minimum,
            double budget,
            DefaultSpendLimitForecastStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.expiresAt = expiresAt;
        this.interestRate = interestRate;
        this.currency = currency;
        this.capacity = capacity;
        this.priority = priority;
        this.version = version;
        this.minimum = minimum;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getPriority() {
        return priority;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getBudget() {
        return budget;
    }

    public DefaultSpendLimitForecastStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultSpendLimitForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultSpendLimitForecastStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DefaultSpendLimitForecastStatus.APPROVED;
            }
            case APPROVED -> {
                return next == DefaultSpendLimitForecastStatus.REJECTED || next == DefaultSpendLimitForecastStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultSpendLimitForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default spend limit forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedLoad() {
        return Math.round((double) expiresAt * (double) priority * 100.0) / 100.0;
    }

    public DefaultSpendLimitForecast copy() {
        return new DefaultSpendLimitForecast(
                code,
                name,
                taxRate,
                expiresAt,
                interestRate,
                currency,
                capacity,
                priority,
                version,
                minimum,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
