package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.text.Text;

/** A lenient remeasurement ledger. Its code is unique within a tenant. */
public final class LenientRemeasurementLedger {
    private String code;
    private final String label;
    private final boolean approved;
    private String externalRef;
    private final double amount;
    private final double rate;
    private final int bookingDate;
    private final double fxRate;
    private final String title;
    private LenientRemeasurementLedgerStatus status;

    public LenientRemeasurementLedger(
            String code,
            String label,
            boolean approved,
            String externalRef,
            double amount,
            double rate,
            int bookingDate,
            double fxRate,
            String title,
            LenientRemeasurementLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.externalRef = externalRef;
        this.amount = amount;
        this.rate = rate;
        this.bookingDate = bookingDate;
        this.fxRate = fxRate;
        this.title = title;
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

    public boolean isApproved() {
        return approved;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getAmount() {
        return amount;
    }

    public double getRate() {
        return rate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTitle() {
        return title;
    }

    public LenientRemeasurementLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRemeasurementLedgerStatus status) {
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

    public boolean canMoveTo(LenientRemeasurementLedgerStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == LenientRemeasurementLedgerStatus.ACTIVE || next == LenientRemeasurementLedgerStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == LenientRemeasurementLedgerStatus.SUSPENDED || next == LenientRemeasurementLedgerStatus.CLOSED;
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

    public void moveTo(LenientRemeasurementLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient remeasurement ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveValue() {
        return Math.round((fxRate - amount) * 100.0) / 100.0;
    }

    public LenientRemeasurementLedger copy() {
        return new LenientRemeasurementLedger(
                code,
                label,
                approved,
                externalRef,
                amount,
                rate,
                bookingDate,
                fxRate,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
