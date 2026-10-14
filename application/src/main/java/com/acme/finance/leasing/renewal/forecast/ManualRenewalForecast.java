package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.text.Text;

/** A manual renewal forecast. Its code is unique within a tenant. */
public final class ManualRenewalForecast {
    private final String code;
    private final String name;
    private final double fxRate;
    private final int priority;
    private final double interestRate;
    private ManualRenewalForecastStatus status;

    public ManualRenewalForecast(
            String code,
            String name,
            double fxRate,
            int priority,
            double interestRate,
            ManualRenewalForecastStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.priority = priority;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getPriority() {
        return priority;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public ManualRenewalForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRenewalForecastStatus status) {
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

    public boolean canMoveTo(ManualRenewalForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualRenewalForecastStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ManualRenewalForecastStatus.REVOKED || next == ManualRenewalForecastStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ManualRenewalForecastStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualRenewalForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual renewal forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) priority + interestRate) * 100.0) / 100.0;
    }

    public ManualRenewalForecast copy() {
        return new ManualRenewalForecast(code, name, fxRate, priority, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
