package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.text.Text;

/** One fallback allocation forecast, with what the planners need to act on it. */
public final class FallbackAllocationForecast {
    private final String code;
    private final String title;
    private final double floorValue;
    private final int quantity;
    private final String checksum;
    private final String region;
    private FallbackAllocationForecastStatus status;

    public FallbackAllocationForecast(
            String code,
            String title,
            double floorValue,
            int quantity,
            String checksum,
            String region,
            FallbackAllocationForecastStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.quantity = quantity;
        this.checksum = checksum;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getRegion() {
        return region;
    }

    public FallbackAllocationForecastStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackAllocationForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackAllocationForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FallbackAllocationForecastStatus.GRANTED;
            }
            case GRANTED -> {
                return next == FallbackAllocationForecastStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == FallbackAllocationForecastStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackAllocationForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback allocation forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netVolume() {
        return Math.round(floorValue * (double) quantity * 100.0) / 100.0;
    }

    public FallbackAllocationForecast copy() {
        return new FallbackAllocationForecast(code, title, floorValue, quantity, checksum, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
