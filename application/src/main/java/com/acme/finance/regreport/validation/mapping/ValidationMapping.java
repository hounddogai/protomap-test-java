package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.text.Text;

/** One validation mapping, with what the planners need to act on it. */
public final class ValidationMapping {
    private String code;
    private String label;
    private double budget;
    private final String entityCode;
    private final int durationMinutes;
    private final String costCenter;
    private final double floorValue;
    private ValidationMappingStatus status;

    public ValidationMapping(
            String code,
            String label,
            double budget,
            String entityCode,
            int durationMinutes,
            String costCenter,
            double floorValue,
            ValidationMappingStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.entityCode = entityCode;
        this.durationMinutes = durationMinutes;
        this.costCenter = costCenter;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ValidationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ValidationMappingStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netExposure() {
        return Math.round((floorValue + (double) durationMinutes) * 100.0) / 100.0;
    }

    public ValidationMapping copy() {
        return new ValidationMapping(code, label, budget, entityCode, durationMinutes, costCenter, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
