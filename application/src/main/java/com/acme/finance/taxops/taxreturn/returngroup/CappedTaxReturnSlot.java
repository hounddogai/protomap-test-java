package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;

/** The record of a capped tax return slot and its current status. */
public final class CappedTaxReturnSlot {
    private String code;
    private String name;
    private final int windowDays;
    private final String ledgerCode;
    private double rate;
    private double maximum;
    private final int bookingDate;
    private final double weight;
    private final double amount;
    private CappedTaxReturnSlotStatus status;

    public CappedTaxReturnSlot(
            String code,
            String name,
            int windowDays,
            String ledgerCode,
            double rate,
            double maximum,
            int bookingDate,
            double weight,
            double amount,
            CappedTaxReturnSlotStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.ledgerCode = ledgerCode;
        this.rate = rate;
        this.maximum = maximum;
        this.bookingDate = bookingDate;
        this.weight = weight;
        this.amount = amount;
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

    public int getWindowDays() {
        return windowDays;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getWeight() {
        return weight;
    }

    public double getAmount() {
        return amount;
    }

    public CappedTaxReturnSlotStatus getStatus() {
        return status;
    }

    public void setStatus(CappedTaxReturnSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedTaxReturnSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CappedTaxReturnSlotStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == CappedTaxReturnSlotStatus.COMPLETED || next == CappedTaxReturnSlotStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedTaxReturnSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped tax return slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netLoad() {
        return Math.round((amount + maximum) * 100.0) / 100.0;
    }

    public CappedTaxReturnSlot copy() {
        return new CappedTaxReturnSlot(
                code,
                name,
                windowDays,
                ledgerCode,
                rate,
                maximum,
                bookingDate,
                weight,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
