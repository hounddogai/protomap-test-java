package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.text.Text;

/** A seasonal policy breach forecast. Its code is unique within a tenant. */
public final class SeasonalPolicyBreachForecast {
    private final String code;
    private final String name;
    private final double fxRate;
    private int expiresAt;
    private final int durationMinutes;
    private final double budget;
    private final int endsAt;
    private final double interestRate;
    private final double floorValue;
    private final int windowDays;
    private final double amount;
    private SeasonalPolicyBreachForecastStatus status;

    public SeasonalPolicyBreachForecast(
            String code,
            String name,
            double fxRate,
            int expiresAt,
            int durationMinutes,
            double budget,
            int endsAt,
            double interestRate,
            double floorValue,
            int windowDays,
            double amount,
            SeasonalPolicyBreachForecastStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.expiresAt = expiresAt;
        this.durationMinutes = durationMinutes;
        this.budget = budget;
        this.endsAt = endsAt;
        this.interestRate = interestRate;
        this.floorValue = floorValue;
        this.windowDays = windowDays;
        this.amount = amount;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getBudget() {
        return budget;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getAmount() {
        return amount;
    }

    public SeasonalPolicyBreachForecastStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPolicyBreachForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalPolicyBreachForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == SeasonalPolicyBreachForecastStatus.READY || next == SeasonalPolicyBreachForecastStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == SeasonalPolicyBreachForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalPolicyBreachForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal policy breach forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedValue() {
        return Math.round((fxRate + interestRate) * 100.0) / 100.0;
    }

    public SeasonalPolicyBreachForecast copy() {
        return new SeasonalPolicyBreachForecast(
                code,
                name,
                fxRate,
                expiresAt,
                durationMinutes,
                budget,
                endsAt,
                interestRate,
                floorValue,
                windowDays,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
