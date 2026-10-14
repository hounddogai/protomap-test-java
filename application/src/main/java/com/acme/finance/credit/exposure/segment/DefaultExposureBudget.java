package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;

/** The record of a default exposure budget and its current status. */
public final class DefaultExposureBudget {
    private String code;
    private String name;
    private final double budget;
    private String timezone;
    private int createdAt;
    private int retries;
    private final double minimum;
    private DefaultExposureBudgetStatus status;

    public DefaultExposureBudget(
            String code,
            String name,
            double budget,
            String timezone,
            int createdAt,
            int retries,
            double minimum,
            DefaultExposureBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.timezone = timezone;
        this.createdAt = createdAt;
        this.retries = retries;
        this.minimum = minimum;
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

    public double getBudget() {
        return budget;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getMinimum() {
        return minimum;
    }

    public DefaultExposureBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultExposureBudgetStatus status) {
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

    public boolean canMoveTo(DefaultExposureBudgetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DefaultExposureBudgetStatus.PUBLISHED || next == DefaultExposureBudgetStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == DefaultExposureBudgetStatus.PUBLISHED || next == DefaultExposureBudgetStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == DefaultExposureBudgetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultExposureBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default exposure budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "default exposure budget", code);
    }

    public double netVolume() {
        return Math.round((double) createdAt * minimum * 100.0) / 100.0;
    }

    public DefaultExposureBudget copy() {
        return new DefaultExposureBudget(code, name, budget, timezone, createdAt, retries, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
