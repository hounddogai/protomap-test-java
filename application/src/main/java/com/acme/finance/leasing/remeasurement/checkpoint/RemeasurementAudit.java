package com.acme.finance.leasing.remeasurement.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement audit and its current status. */
public final class RemeasurementAudit {
    private String code;
    private final String name;
    private double interestRate;
    private final String label;
    private final String category;
    private double exposure;
    private RemeasurementAuditStatus status;

    public RemeasurementAudit(
            String code,
            String name,
            double interestRate,
            String label,
            String category,
            double exposure,
            RemeasurementAuditStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.label = label;
        this.category = category;
        this.exposure = exposure;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public RemeasurementAuditStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementAuditStatus status) {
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

    public boolean canMoveTo(RemeasurementAuditStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RemeasurementAuditStatus.SUSPENDED || next == RemeasurementAuditStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == RemeasurementAuditStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedExposure() {
        return Math.round(exposure * interestRate * 100.0) / 100.0;
    }

    public RemeasurementAudit copy() {
        return new RemeasurementAudit(code, name, interestRate, label, category, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
