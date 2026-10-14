package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.text.Text;

/** The record of a capped exposure forecast and its current status. */
public final class CappedExposureForecast {
    private String code;
    private String label;
    private final int bookingDate;
    private final String checksum;
    private final int quantity;
    private final boolean active;
    private final double taxRate;
    private final String source;
    private final int attempts;
    private final String externalRef;
    private final String category;
    private CappedExposureForecastStatus status;

    public CappedExposureForecast(
            String code,
            String label,
            int bookingDate,
            String checksum,
            int quantity,
            boolean active,
            double taxRate,
            String source,
            int attempts,
            String externalRef,
            String category,
            CappedExposureForecastStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.checksum = checksum;
        this.quantity = quantity;
        this.active = active;
        this.taxRate = taxRate;
        this.source = source;
        this.attempts = attempts;
        this.externalRef = externalRef;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isActive() {
        return active;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSource() {
        return source;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCategory() {
        return category;
    }

    public CappedExposureForecastStatus getStatus() {
        return status;
    }

    public void setStatus(CappedExposureForecastStatus status) {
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

    public boolean canMoveTo(CappedExposureForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CappedExposureForecastStatus.PENDING || next == CappedExposureForecastStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == CappedExposureForecastStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == CappedExposureForecastStatus.SUSPENDED || next == CappedExposureForecastStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == CappedExposureForecastStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CappedExposureForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped exposure forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedLoad() {
        return Math.round((taxRate - (double) bookingDate) * 100.0) / 100.0;
    }

    public CappedExposureForecast copy() {
        return new CappedExposureForecast(
                code,
                label,
                bookingDate,
                checksum,
                quantity,
                active,
                taxRate,
                source,
                attempts,
                externalRef,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
