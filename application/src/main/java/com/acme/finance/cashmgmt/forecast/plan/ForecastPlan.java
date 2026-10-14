package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.text.Text;

/** One forecast plan, with what the planners need to act on it. */
public final class ForecastPlan {
    private final String code;
    private String label;
    private final String unit;
    private final int tenorDays;
    private String timezone;
    private final String country;
    private int createdAt;
    private int version;
    private final String glAccount;
    private final String externalRef;
    private final int limit;
    private ForecastPlanStatus status;

    public ForecastPlan(
            String code,
            String label,
            String unit,
            int tenorDays,
            String timezone,
            String country,
            int createdAt,
            int version,
            String glAccount,
            String externalRef,
            int limit,
            ForecastPlanStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.tenorDays = tenorDays;
        this.timezone = timezone;
        this.country = country;
        this.createdAt = createdAt;
        this.version = version;
        this.glAccount = glAccount;
        this.externalRef = externalRef;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getUnit() {
        return unit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getCountry() {
        return country;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getLimit() {
        return limit;
    }

    public ForecastPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastPlanStatus status) {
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

    public boolean canMoveTo(ForecastPlanStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ForecastPlanStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == ForecastPlanStatus.SUSPENDED || next == ForecastPlanStatus.CLOSED;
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
                return next == ForecastPlanStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ForecastPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) version - (double) createdAt) * 100.0) / 100.0;
    }

    public ForecastPlan copy() {
        return new ForecastPlan(
                code,
                label,
                unit,
                tenorDays,
                timezone,
                country,
                createdAt,
                version,
                glAccount,
                externalRef,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
