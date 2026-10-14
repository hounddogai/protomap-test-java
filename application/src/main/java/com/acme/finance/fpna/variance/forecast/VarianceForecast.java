package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.text.Text;

/** A variance forecast as the variance team keeps it. */
public final class VarianceForecast {
    private final String code;
    private final String label;
    private final double interestRate;
    private final double floorValue;
    private final boolean approved;
    private String entityCode;
    private final double amount;
    private VarianceForecastStatus status;

    public VarianceForecast(
            String code,
            String label,
            double interestRate,
            double floorValue,
            boolean approved,
            String entityCode,
            double amount,
            VarianceForecastStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.floorValue = floorValue;
        this.approved = approved;
        this.entityCode = entityCode;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getAmount() {
        return amount;
    }

    public VarianceForecastStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceForecastStatus status) {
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

    public boolean canMoveTo(VarianceForecastStatus next) {
        switch (status) {
            case NEW -> {
                return next == VarianceForecastStatus.DONE || next == VarianceForecastStatus.FAILED;
            }
            case QUEUED -> {
                return next == VarianceForecastStatus.DONE || next == VarianceForecastStatus.FAILED;
            }
            case RUNNING -> {
                return next == VarianceForecastStatus.DONE || next == VarianceForecastStatus.FAILED;
            }
            case DONE -> {
                return next == VarianceForecastStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(VarianceForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((amount - floorValue) * 100.0) / 100.0;
    }

    public VarianceForecast copy() {
        return new VarianceForecast(code, label, interestRate, floorValue, approved, entityCode, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
