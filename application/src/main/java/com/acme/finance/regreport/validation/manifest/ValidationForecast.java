package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.text.Text;

/** One validation forecast, with what the planners need to act on it. */
public final class ValidationForecast {
    private String code;
    private String name;
    private final double minimum;
    private final double weight;
    private final String entityCode;
    private double margin;
    private ValidationForecastStatus status;

    public ValidationForecast(
            String code,
            String name,
            double minimum,
            double weight,
            String entityCode,
            double margin,
            ValidationForecastStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.weight = weight;
        this.entityCode = entityCode;
        this.margin = margin;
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

    public double getMinimum() {
        return minimum;
    }

    public double getWeight() {
        return weight;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public ValidationForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ValidationForecastStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ValidationForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "validation forecast", code);
    }

    public double netValue() {
        return Math.round(weight * margin * 100.0) / 100.0;
    }

    public ValidationForecast copy() {
        return new ValidationForecast(code, name, minimum, weight, entityCode, margin, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
