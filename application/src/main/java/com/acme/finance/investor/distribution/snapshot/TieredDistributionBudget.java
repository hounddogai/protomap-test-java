package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a tiered distribution budget and its current status. */
public final class TieredDistributionBudget {
    private String code;
    private String name;
    private int updatedAt;
    private final double rate;
    private final Map<String, String> attributes;
    private final int windowDays;
    private TieredDistributionBudgetStatus status;

    public TieredDistributionBudget(
            String code,
            String name,
            int updatedAt,
            double rate,
            Map<String, String> attributes,
            int windowDays,
            TieredDistributionBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.rate = rate;
        this.attributes = attributes;
        this.windowDays = windowDays;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getRate() {
        return rate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public TieredDistributionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(TieredDistributionBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredDistributionBudgetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TieredDistributionBudgetStatus.DONE || next == TieredDistributionBudgetStatus.FAILED;
            }
            case RUNNING -> {
                return next == TieredDistributionBudgetStatus.DONE || next == TieredDistributionBudgetStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredDistributionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered distribution budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedVolume() {
        return Math.round((rate - (double) windowDays) * 100.0) / 100.0;
    }

    public TieredDistributionBudget copy() {
        return new TieredDistributionBudget(code, name, updatedAt, rate, attributes, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
