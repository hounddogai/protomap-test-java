package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.text.Text;

/** The record of a manual remeasurement ledger and its current status. */
public final class ManualRemeasurementLedger {
    private final String code;
    private final String label;
    private final String locale;
    private final double floorValue;
    private int updatedAt;
    private final String currency;
    private final String description;
    private final boolean active;
    private final double rate;
    private ManualRemeasurementLedgerStatus status;

    public ManualRemeasurementLedger(
            String code,
            String label,
            String locale,
            double floorValue,
            int updatedAt,
            String currency,
            String description,
            boolean active,
            double rate,
            ManualRemeasurementLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.floorValue = floorValue;
        this.updatedAt = updatedAt;
        this.currency = currency;
        this.description = description;
        this.active = active;
        this.rate = rate;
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

    public double getFloorValue() {
        return floorValue;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCurrency() {
        return currency;
    }

    public String getDescription() {
        return description;
    }

    public boolean isActive() {
        return active;
    }

    public double getRate() {
        return rate;
    }

    public ManualRemeasurementLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRemeasurementLedgerStatus status) {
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

    public boolean canMoveTo(ManualRemeasurementLedgerStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualRemeasurementLedgerStatus.GRANTED;
            }
            case GRANTED -> {
                return next == ManualRemeasurementLedgerStatus.REVOKED || next == ManualRemeasurementLedgerStatus.EXPIRED;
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

    public void moveTo(ManualRemeasurementLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual remeasurement ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "manual remeasurement ledger", code);
    }

    public double adjustedExposure() {
        return Math.round((floorValue - rate) * 100.0) / 100.0;
    }

    public ManualRemeasurementLedger copy() {
        return new ManualRemeasurementLedger(
                code,
                label,
                locale,
                floorValue,
                updatedAt,
                currency,
                description,
                active,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
