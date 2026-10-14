package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.text.Text;

/** A receipt profile. Its code is unique within a tenant. */
public final class ReceiptProfile {
    private final String code;
    private final String label;
    private final int valueDate;
    private final String notes;
    private final String country;
    private final String checksum;
    private final double minimum;
    private final int attempts;
    private final String timezone;
    private final boolean visible;
    private ReceiptProfileStatus status;

    public ReceiptProfile(
            String code,
            String label,
            int valueDate,
            String notes,
            String country,
            String checksum,
            double minimum,
            int attempts,
            String timezone,
            boolean visible,
            ReceiptProfileStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.notes = notes;
        this.country = country;
        this.checksum = checksum;
        this.minimum = minimum;
        this.attempts = attempts;
        this.timezone = timezone;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getNotes() {
        return notes;
    }

    public String getCountry() {
        return country;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isVisible() {
        return visible;
    }

    public ReceiptProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptProfileStatus status) {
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

    public boolean canMoveTo(ReceiptProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ReceiptProfileStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ReceiptProfileStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveExposure() {
        return Math.round((minimum - (double) valueDate) * 100.0) / 100.0;
    }

    public ReceiptProfile copy() {
        return new ReceiptProfile(
                code,
                label,
                valueDate,
                notes,
                country,
                checksum,
                minimum,
                attempts,
                timezone,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
