package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A forecast override. Its code is unique within a tenant. */
public final class ForecastOverride {
    private final String code;
    private String name;
    private double principal;
    private final String counterparty;
    private final Map<String, String> attributes;
    private final double threshold;
    private final double cost;
    private double interestRate;
    private final double floorValue;
    private final double rate;
    private String glAccount;
    private ForecastOverrideStatus status;

    public ForecastOverride(
            String code,
            String name,
            double principal,
            String counterparty,
            Map<String, String> attributes,
            double threshold,
            double cost,
            double interestRate,
            double floorValue,
            double rate,
            String glAccount,
            ForecastOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.counterparty = counterparty;
        this.attributes = attributes;
        this.threshold = threshold;
        this.cost = cost;
        this.interestRate = interestRate;
        this.floorValue = floorValue;
        this.rate = rate;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getCost() {
        return cost;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getRate() {
        return rate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public ForecastOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastOverrideStatus status) {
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

    public boolean canMoveTo(ForecastOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ForecastOverrideStatus.IN_PROGRESS || next == ForecastOverrideStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ForecastOverrideStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ForecastOverrideStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ForecastOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double weightedTotal() {
        return Math.round(principal * threshold * 100.0) / 100.0;
    }

    public ForecastOverride copy() {
        return new ForecastOverride(
                code,
                name,
                principal,
                counterparty,
                attributes,
                threshold,
                cost,
                interestRate,
                floorValue,
                rate,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
