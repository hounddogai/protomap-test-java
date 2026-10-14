package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.text.Text;

/** A adaptive schedule forecast. Its code is unique within a tenant. */
public final class AdaptiveScheduleForecast {
    private final String code;
    private final String name;
    private final String checksum;
    private double floorValue;
    private final int durationMinutes;
    private final boolean archived;
    private String invoiceRef;
    private AdaptiveScheduleForecastStatus status;

    public AdaptiveScheduleForecast(
            String code,
            String name,
            String checksum,
            double floorValue,
            int durationMinutes,
            boolean archived,
            String invoiceRef,
            AdaptiveScheduleForecastStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.floorValue = floorValue;
        this.durationMinutes = durationMinutes;
        this.archived = archived;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public AdaptiveScheduleForecastStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveScheduleForecastStatus status) {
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

    public boolean canMoveTo(AdaptiveScheduleForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AdaptiveScheduleForecastStatus.GRANTED || next == AdaptiveScheduleForecastStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == AdaptiveScheduleForecastStatus.REVOKED;
            }
            case REVOKED -> {
                return next == AdaptiveScheduleForecastStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveScheduleForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive schedule forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) durationMinutes - floorValue) * 100.0) / 100.0;
    }

    public AdaptiveScheduleForecast copy() {
        return new AdaptiveScheduleForecast(
                code,
                name,
                checksum,
                floorValue,
                durationMinutes,
                archived,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
