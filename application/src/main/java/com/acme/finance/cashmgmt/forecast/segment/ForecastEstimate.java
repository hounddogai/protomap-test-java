package com.acme.finance.cashmgmt.forecast.segment;

import com.acme.finance.kit.text.Text;

/** A forecast estimate as the forecast team keeps it. */
public final class ForecastEstimate {
    private String code;
    private String title;
    private final boolean active;
    private int tenorDays;
    private String timezone;
    private ForecastEstimateStatus status;

    public ForecastEstimate(
            String code,
            String title,
            boolean active,
            int tenorDays,
            String timezone,
            ForecastEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.tenorDays = tenorDays;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isActive() {
        return active;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public ForecastEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ForecastEstimateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ForecastEstimateStatus.PUBLISHED || next == ForecastEstimateStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == ForecastEstimateStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "forecast estimate", code);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public ForecastEstimate copy() {
        return new ForecastEstimate(code, title, active, tenorDays, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
