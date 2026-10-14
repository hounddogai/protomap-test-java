package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.text.Text;

/** A forecast allocation as the forecast team keeps it. */
public final class ForecastAllocation {
    private final String code;
    private final String title;
    private final String locale;
    private final double floorValue;
    private final String country;
    private final String description;
    private final int durationMinutes;
    private final String ownerId;
    private ForecastAllocationStatus status;

    public ForecastAllocation(
            String code,
            String title,
            String locale,
            double floorValue,
            String country,
            String description,
            int durationMinutes,
            String ownerId,
            ForecastAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.floorValue = floorValue;
        this.country = country;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCountry() {
        return country;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ForecastAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastAllocationStatus status) {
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

    public boolean canMoveTo(ForecastAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ForecastAllocationStatus.PUBLISHED || next == ForecastAllocationStatus.RETIRED;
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

    public void moveTo(ForecastAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) durationMinutes - floorValue) * 100.0) / 100.0;
    }

    public ForecastAllocation copy() {
        return new ForecastAllocation(
                code,
                title,
                locale,
                floorValue,
                country,
                description,
                durationMinutes,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
