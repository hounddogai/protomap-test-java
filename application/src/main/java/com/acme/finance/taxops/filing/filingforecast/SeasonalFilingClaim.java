package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.text.Text;

/** A seasonal filing claim as the filing team keeps it. */
public final class SeasonalFilingClaim {
    private String code;
    private String name;
    private String externalRef;
    private final int bookingDate;
    private final String timezone;
    private final String title;
    private final String unit;
    private double fxRate;
    private SeasonalFilingClaimStatus status;

    public SeasonalFilingClaim(
            String code,
            String name,
            String externalRef,
            int bookingDate,
            String timezone,
            String title,
            String unit,
            double fxRate,
            SeasonalFilingClaimStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.bookingDate = bookingDate;
        this.timezone = timezone;
        this.title = title;
        this.unit = unit;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public SeasonalFilingClaimStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalFilingClaimStatus status) {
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

    public boolean canMoveTo(SeasonalFilingClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SeasonalFilingClaimStatus.PENDING || next == SeasonalFilingClaimStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == SeasonalFilingClaimStatus.ACTIVE || next == SeasonalFilingClaimStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == SeasonalFilingClaimStatus.SUSPENDED || next == SeasonalFilingClaimStatus.CLOSED;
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

    public void moveTo(SeasonalFilingClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal filing claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round(((double) bookingDate - fxRate) * 100.0) / 100.0;
    }

    public SeasonalFilingClaim copy() {
        return new SeasonalFilingClaim(code, name, externalRef, bookingDate, timezone, title, unit, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
