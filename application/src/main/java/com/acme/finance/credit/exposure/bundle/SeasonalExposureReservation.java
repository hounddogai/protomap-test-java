package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.text.Text;

/** A seasonal exposure reservation as the exposure team keeps it. */
public final class SeasonalExposureReservation {
    private String code;
    private final String title;
    private String notes;
    private final int attempts;
    private int revision;
    private int tenorDays;
    private String country;
    private final String currency;
    private final String counterparty;
    private final String contactEmail;
    private SeasonalExposureReservationStatus status;

    public SeasonalExposureReservation(
            String code,
            String title,
            String notes,
            int attempts,
            int revision,
            int tenorDays,
            String country,
            String currency,
            String counterparty,
            String contactEmail,
            SeasonalExposureReservationStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.attempts = attempts;
        this.revision = revision;
        this.tenorDays = tenorDays;
        this.country = country;
        this.currency = currency;
        this.counterparty = counterparty;
        this.contactEmail = contactEmail;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public SeasonalExposureReservationStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalExposureReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalExposureReservationStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SeasonalExposureReservationStatus.RESOLVED || next == SeasonalExposureReservationStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == SeasonalExposureReservationStatus.RESOLVED || next == SeasonalExposureReservationStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == SeasonalExposureReservationStatus.REOPENED || next == SeasonalExposureReservationStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalExposureReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal exposure reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round(((double) revision + (double) tenorDays) * 100.0) / 100.0;
    }

    public SeasonalExposureReservation copy() {
        return new SeasonalExposureReservation(
                code,
                title,
                notes,
                attempts,
                revision,
                tenorDays,
                country,
                currency,
                counterparty,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
