package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.text.Text;

/** A capped remeasurement summary as the remeasurement team keeps it. */
public final class CappedRemeasurementSummary {
    private final String code;
    private String label;
    private String locale;
    private final String phone;
    private final String ownerId;
    private final String notes;
    private final String unit;
    private final double taxRate;
    private CappedRemeasurementSummaryStatus status;

    public CappedRemeasurementSummary(
            String code,
            String label,
            String locale,
            String phone,
            String ownerId,
            String notes,
            String unit,
            double taxRate,
            CappedRemeasurementSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.phone = phone;
        this.ownerId = ownerId;
        this.notes = notes;
        this.unit = unit;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getPhone() {
        return phone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getNotes() {
        return notes;
    }

    public String getUnit() {
        return unit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public CappedRemeasurementSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRemeasurementSummaryStatus status) {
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

    public boolean canMoveTo(CappedRemeasurementSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CappedRemeasurementSummaryStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedRemeasurementSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped remeasurement summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return taxRate;
    }

    public CappedRemeasurementSummary copy() {
        return new CappedRemeasurementSummary(code, label, locale, phone, ownerId, notes, unit, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
