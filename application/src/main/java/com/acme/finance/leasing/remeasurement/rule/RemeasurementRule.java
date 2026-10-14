package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;

/** A remeasurement rule. Its code is unique within a tenant. */
public final class RemeasurementRule {
    private String code;
    private final String title;
    private double floorValue;
    private final String label;
    private int attempts;
    private final String country;
    private final int valueDate;
    private final String name;
    private RemeasurementRuleStatus status;

    public RemeasurementRule(
            String code,
            String title,
            double floorValue,
            String label,
            int attempts,
            String country,
            int valueDate,
            String name,
            RemeasurementRuleStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.label = label;
        this.attempts = attempts;
        this.country = country;
        this.valueDate = valueDate;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getLabel() {
        return label;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getCountry() {
        return country;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getName() {
        return name;
    }

    public RemeasurementRuleStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementRuleStatus status) {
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

    public boolean canMoveTo(RemeasurementRuleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RemeasurementRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "remeasurement rule", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) valueDate - (double) attempts) * 100.0) / 100.0;
    }

    public RemeasurementRule copy() {
        return new RemeasurementRule(code, title, floorValue, label, attempts, country, valueDate, name, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
