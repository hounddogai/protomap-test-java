package com.acme.finance.investor.capitalcall.variance;

import com.acme.finance.kit.text.Text;

/** A adaptive capital call budget. Its code is unique within a tenant. */
public final class AdaptiveCapitalCallBudget {
    private final String code;
    private final String name;
    private int retries;
    private final int tenorDays;
    private String entityCode;
    private String fiscalPeriod;
    private final String ownerId;
    private final double cost;
    private final int attempts;
    private final double margin;
    private final double fxRate;
    private AdaptiveCapitalCallBudgetStatus status;

    public AdaptiveCapitalCallBudget(
            String code,
            String name,
            int retries,
            int tenorDays,
            String entityCode,
            String fiscalPeriod,
            String ownerId,
            double cost,
            int attempts,
            double margin,
            double fxRate,
            AdaptiveCapitalCallBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.tenorDays = tenorDays;
        this.entityCode = entityCode;
        this.fiscalPeriod = fiscalPeriod;
        this.ownerId = ownerId;
        this.cost = cost;
        this.attempts = attempts;
        this.margin = margin;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getCost() {
        return cost;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMargin() {
        return margin;
    }

    public double getFxRate() {
        return fxRate;
    }

    public AdaptiveCapitalCallBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCapitalCallBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveCapitalCallBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == AdaptiveCapitalCallBudgetStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == AdaptiveCapitalCallBudgetStatus.REOPENED || next == AdaptiveCapitalCallBudgetStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveCapitalCallBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive capital call budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) retries + (double) attempts) * 100.0) / 100.0;
    }

    public AdaptiveCapitalCallBudget copy() {
        return new AdaptiveCapitalCallBudget(
                code,
                name,
                retries,
                tenorDays,
                entityCode,
                fiscalPeriod,
                ownerId,
                cost,
                attempts,
                margin,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
