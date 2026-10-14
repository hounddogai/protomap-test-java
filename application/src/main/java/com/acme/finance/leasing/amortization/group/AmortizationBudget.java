package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A amortization budget. Its code is unique within a tenant. */
public final class AmortizationBudget {
    private final String code;
    private final String name;
    private int expiresAt;
    private double minimum;
    private final int quantity;
    private double ratio;
    private final int capacity;
    private final Map<String, String> attributes;
    private String country;
    private final double weight;
    private AmortizationBudgetStatus status;

    public AmortizationBudget(
            String code,
            String name,
            int expiresAt,
            double minimum,
            int quantity,
            double ratio,
            int capacity,
            Map<String, String> attributes,
            String country,
            double weight,
            AmortizationBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.minimum = minimum;
        this.quantity = quantity;
        this.ratio = ratio;
        this.capacity = capacity;
        this.attributes = attributes;
        this.country = country;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getCapacity() {
        return capacity;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getWeight() {
        return weight;
    }

    public AmortizationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationBudgetStatus status) {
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

    public boolean canMoveTo(AmortizationBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AmortizationBudgetStatus.REJECTED || next == AmortizationBudgetStatus.WITHDRAWN;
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

    public void moveTo(AmortizationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "amortization budget", code);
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

    public double netValue() {
        return Math.round((double) quantity * weight * 100.0) / 100.0;
    }

    public AmortizationBudget copy() {
        return new AmortizationBudget(
                code,
                name,
                expiresAt,
                minimum,
                quantity,
                ratio,
                capacity,
                attributes,
                country,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
