package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a fallback tax lot budget and its current status. */
public final class FallbackTaxLotBudget {
    private String code;
    private final String label;
    private String description;
    private double fxRate;
    private final double rate;
    private FallbackTaxLotBudgetStatus status;

    public FallbackTaxLotBudget(
            String code,
            String label,
            String description,
            double fxRate,
            double rate,
            FallbackTaxLotBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.fxRate = fxRate;
        this.rate = rate;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getRate() {
        return rate;
    }

    public FallbackTaxLotBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackTaxLotBudgetStatus status) {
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

    public boolean canMoveTo(FallbackTaxLotBudgetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackTaxLotBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback tax lot budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round((fxRate - rate) * 100.0) / 100.0;
    }

    public FallbackTaxLotBudget copy() {
        return new FallbackTaxLotBudget(code, label, description, fxRate, rate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
