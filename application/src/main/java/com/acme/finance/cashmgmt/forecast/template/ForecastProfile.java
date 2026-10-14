package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.text.Text;

/** A forecast profile as the forecast team keeps it. */
public final class ForecastProfile {
    private final String code;
    private final String label;
    private final String reviewer;
    private final String name;
    private final String counterparty;
    private final double weight;
    private final double principal;
    private final double ceiling;
    private final double fxRate;
    private ForecastProfileStatus status;

    public ForecastProfile(
            String code,
            String label,
            String reviewer,
            String name,
            String counterparty,
            double weight,
            double principal,
            double ceiling,
            double fxRate,
            ForecastProfileStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.name = name;
        this.counterparty = counterparty;
        this.weight = weight;
        this.principal = principal;
        this.ceiling = ceiling;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getWeight() {
        return weight;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getFxRate() {
        return fxRate;
    }

    public ForecastProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastProfileStatus status) {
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

    public boolean canMoveTo(ForecastProfileStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ForecastProfileStatus.RESOLVED || next == ForecastProfileStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ForecastProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "forecast profile", code);
    }

    public double weightedTotal() {
        return Math.round(ceiling * weight * 100.0) / 100.0;
    }

    public ForecastProfile copy() {
        return new ForecastProfile(
                code,
                label,
                reviewer,
                name,
                counterparty,
                weight,
                principal,
                ceiling,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
