package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a policy breach profile and its current status. */
public final class PolicyBreachProfile {
    private final String code;
    private String title;
    private final String externalRef;
    private final Map<String, String> attributes;
    private final int tenorDays;
    private String locale;
    private final int priority;
    private final double floorValue;
    private int valueDate;
    private final double weight;
    private final double exposure;
    private PolicyBreachProfileStatus status;

    public PolicyBreachProfile(
            String code,
            String title,
            String externalRef,
            Map<String, String> attributes,
            int tenorDays,
            String locale,
            int priority,
            double floorValue,
            int valueDate,
            double weight,
            double exposure,
            PolicyBreachProfileStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.attributes = attributes;
        this.tenorDays = tenorDays;
        this.locale = locale;
        this.priority = priority;
        this.floorValue = floorValue;
        this.valueDate = valueDate;
        this.weight = weight;
        this.exposure = exposure;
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

    public String getExternalRef() {
        return externalRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getPriority() {
        return priority;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getWeight() {
        return weight;
    }

    public double getExposure() {
        return exposure;
    }

    public PolicyBreachProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachProfileStatus status) {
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

    public boolean canMoveTo(PolicyBreachProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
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

    public double adjustedVolume() {
        return Math.round(((double) tenorDays - exposure) * 100.0) / 100.0;
    }

    public PolicyBreachProfile copy() {
        return new PolicyBreachProfile(
                code,
                title,
                externalRef,
                attributes,
                tenorDays,
                locale,
                priority,
                floorValue,
                valueDate,
                weight,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
