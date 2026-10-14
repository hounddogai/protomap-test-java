package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a primary forecast item and its current status. */
public final class PrimaryForecastItem {
    private final String code;
    private final String label;
    private String entityCode;
    private double budget;
    private final String phone;
    private final Map<String, String> attributes;
    private PrimaryForecastItemStatus status;

    public PrimaryForecastItem(
            String code,
            String label,
            String entityCode,
            double budget,
            String phone,
            Map<String, String> attributes,
            PrimaryForecastItemStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.budget = budget;
        this.phone = phone;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getPhone() {
        return phone;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public PrimaryForecastItemStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryForecastItemStatus status) {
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

    public boolean canMoveTo(PrimaryForecastItemStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PrimaryForecastItemStatus.REJECTED || next == PrimaryForecastItemStatus.WITHDRAWN;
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

    public void moveTo(PrimaryForecastItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary forecast item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary forecast item", code);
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

    public double measuredValue() {
        return budget;
    }

    public PrimaryForecastItem copy() {
        return new PrimaryForecastItem(code, label, entityCode, budget, phone, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
