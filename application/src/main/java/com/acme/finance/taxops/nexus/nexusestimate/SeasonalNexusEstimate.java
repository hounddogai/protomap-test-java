package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.text.Text;

/** One seasonal nexus estimate, with what the planners need to act on it. */
public final class SeasonalNexusEstimate {
    private final String code;
    private final String label;
    private final String locale;
    private final String unit;
    private final int attempts;
    private final String externalRef;
    private final int bookingDate;
    private SeasonalNexusEstimateStatus status;

    public SeasonalNexusEstimate(
            String code,
            String label,
            String locale,
            String unit,
            int attempts,
            String externalRef,
            int bookingDate,
            SeasonalNexusEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.unit = unit;
        this.attempts = attempts;
        this.externalRef = externalRef;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public String getUnit() {
        return unit;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public SeasonalNexusEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalNexusEstimateStatus status) {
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

    public boolean canMoveTo(SeasonalNexusEstimateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SeasonalNexusEstimateStatus.PUBLISHED || next == SeasonalNexusEstimateStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == SeasonalNexusEstimateStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == SeasonalNexusEstimateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalNexusEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal nexus estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedVolume() {
        return Math.round(((double) bookingDate + (double) attempts) * 100.0) / 100.0;
    }

    public SeasonalNexusEstimate copy() {
        return new SeasonalNexusEstimate(code, label, locale, unit, attempts, externalRef, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
