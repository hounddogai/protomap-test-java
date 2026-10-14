package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.text.Text;

/** A forecast variance as the forecast team keeps it. */
public final class ForecastVariance {
    private String code;
    private String title;
    private String unit;
    private final int graceDays;
    private final boolean pinned;
    private final int limit;
    private int capacity;
    private String fiscalPeriod;
    private ForecastVarianceStatus status;

    public ForecastVariance(
            String code,
            String title,
            String unit,
            int graceDays,
            boolean pinned,
            int limit,
            int capacity,
            String fiscalPeriod,
            ForecastVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.graceDays = graceDays;
        this.pinned = pinned;
        this.limit = limit;
        this.capacity = capacity;
        this.fiscalPeriod = fiscalPeriod;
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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getLimit() {
        return limit;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public ForecastVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastVarianceStatus status) {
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

    public boolean canMoveTo(ForecastVarianceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ForecastVarianceStatus.PUBLISHED || next == ForecastVarianceStatus.RETIRED;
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

    public void moveTo(ForecastVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) capacity - (double) limit) * 100.0) / 100.0;
    }

    public ForecastVariance copy() {
        return new ForecastVariance(code, title, unit, graceDays, pinned, limit, capacity, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
