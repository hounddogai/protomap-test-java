package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.text.Text;

/** The record of a lenient forecast reservation and its current status. */
public final class LenientForecastReservation {
    private String code;
    private String label;
    private String timezone;
    private String contactEmail;
    private final String externalRef;
    private final String reviewer;
    private final int retries;
    private final String invoiceRef;
    private final int valueDate;
    private LenientForecastReservationStatus status;

    public LenientForecastReservation(
            String code,
            String label,
            String timezone,
            String contactEmail,
            String externalRef,
            String reviewer,
            int retries,
            String invoiceRef,
            int valueDate,
            LenientForecastReservationStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.contactEmail = contactEmail;
        this.externalRef = externalRef;
        this.reviewer = reviewer;
        this.retries = retries;
        this.invoiceRef = invoiceRef;
        this.valueDate = valueDate;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRetries() {
        return retries;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getValueDate() {
        return valueDate;
    }

    public LenientForecastReservationStatus getStatus() {
        return status;
    }

    public void setStatus(LenientForecastReservationStatus status) {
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

    public boolean canMoveTo(LenientForecastReservationStatus next) {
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
                return next == LenientForecastReservationStatus.PUBLISHED || next == LenientForecastReservationStatus.RETIRED;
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

    public void moveTo(LenientForecastReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient forecast reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedExposure() {
        return Math.round(((double) retries + (double) valueDate) * 100.0) / 100.0;
    }

    public LenientForecastReservation copy() {
        return new LenientForecastReservation(
                code,
                label,
                timezone,
                contactEmail,
                externalRef,
                reviewer,
                retries,
                invoiceRef,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
