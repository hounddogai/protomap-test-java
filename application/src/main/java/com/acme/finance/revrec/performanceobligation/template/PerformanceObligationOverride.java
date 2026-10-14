package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.text.Text;

/** A performance obligation override. Its code is unique within a tenant. */
public final class PerformanceObligationOverride {
    private final String code;
    private final String name;
    private final double margin;
    private final String glAccount;
    private final double cost;
    private final String fiscalPeriod;
    private final double maximum;
    private final String title;
    private final boolean archived;
    private final String region;
    private PerformanceObligationOverrideStatus status;

    public PerformanceObligationOverride(
            String code,
            String name,
            double margin,
            String glAccount,
            double cost,
            String fiscalPeriod,
            double maximum,
            String title,
            boolean archived,
            String region,
            PerformanceObligationOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.glAccount = glAccount;
        this.cost = cost;
        this.fiscalPeriod = fiscalPeriod;
        this.maximum = maximum;
        this.title = title;
        this.archived = archived;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMargin() {
        return margin;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCost() {
        return cost;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getRegion() {
        return region;
    }

    public PerformanceObligationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationOverrideStatus status) {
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

    public boolean canMoveTo(PerformanceObligationOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PerformanceObligationOverrideStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == PerformanceObligationOverrideStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PerformanceObligationOverrideStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedValue() {
        return Math.round((cost - maximum) * 100.0) / 100.0;
    }

    public PerformanceObligationOverride copy() {
        return new PerformanceObligationOverride(
                code,
                name,
                margin,
                glAccount,
                cost,
                fiscalPeriod,
                maximum,
                title,
                archived,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
