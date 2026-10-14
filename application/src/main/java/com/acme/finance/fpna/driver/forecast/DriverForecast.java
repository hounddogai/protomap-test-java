package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.text.Text;

/** One driver forecast, with what the planners need to act on it. */
public final class DriverForecast {
    private final String code;
    private final String title;
    private final int capacity;
    private final double exposure;
    private final String entityCode;
    private final double principal;
    private final String description;
    private DriverForecastStatus status;

    public DriverForecast(
            String code,
            String title,
            int capacity,
            double exposure,
            String entityCode,
            double principal,
            String description,
            DriverForecastStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.exposure = exposure;
        this.entityCode = entityCode;
        this.principal = principal;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getExposure() {
        return exposure;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getDescription() {
        return description;
    }

    public DriverForecastStatus getStatus() {
        return status;
    }

    public void setStatus(DriverForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverForecastStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DriverForecastStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == DriverForecastStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DriverForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "driver forecast", code);
    }

    public double weightedLoad() {
        return Math.round((exposure + principal) * 100.0) / 100.0;
    }

    public DriverForecast copy() {
        return new DriverForecast(code, title, capacity, exposure, entityCode, principal, description, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
