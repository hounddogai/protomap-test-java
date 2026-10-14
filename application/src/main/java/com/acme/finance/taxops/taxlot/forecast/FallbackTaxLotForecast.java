package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.text.Text;

/** The record of a fallback tax lot forecast and its current status. */
public final class FallbackTaxLotForecast {
    private final String code;
    private String title;
    private final int capacity;
    private double minimum;
    private final int durationMinutes;
    private String ownerId;
    private final String currency;
    private int startsAt;
    private int version;
    private final String summary;
    private FallbackTaxLotForecastStatus status;

    public FallbackTaxLotForecast(
            String code,
            String title,
            int capacity,
            double minimum,
            int durationMinutes,
            String ownerId,
            String currency,
            int startsAt,
            int version,
            String summary,
            FallbackTaxLotForecastStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.minimum = minimum;
        this.durationMinutes = durationMinutes;
        this.ownerId = ownerId;
        this.currency = currency;
        this.startsAt = startsAt;
        this.version = version;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getCurrency() {
        return currency;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSummary() {
        return summary;
    }

    public FallbackTaxLotForecastStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackTaxLotForecastStatus status) {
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

    public boolean canMoveTo(FallbackTaxLotForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == FallbackTaxLotForecastStatus.ACTIVE || next == FallbackTaxLotForecastStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == FallbackTaxLotForecastStatus.SUSPENDED;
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

    public void moveTo(FallbackTaxLotForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback tax lot forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) version + minimum) * 100.0) / 100.0;
    }

    public FallbackTaxLotForecast copy() {
        return new FallbackTaxLotForecast(
                code,
                title,
                capacity,
                minimum,
                durationMinutes,
                ownerId,
                currency,
                startsAt,
                version,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
