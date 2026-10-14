package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.text.Text;

/** A attestation slot as the attestation team keeps it. */
public final class AttestationSlot {
    private final String code;
    private final String name;
    private final int bookingDate;
    private final int limit;
    private final double budget;
    private final String notes;
    private final double taxRate;
    private AttestationSlotStatus status;

    public AttestationSlot(
            String code,
            String name,
            int bookingDate,
            int limit,
            double budget,
            String notes,
            double taxRate,
            AttestationSlotStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.limit = limit;
        this.budget = budget;
        this.notes = notes;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getLimit() {
        return limit;
    }

    public double getBudget() {
        return budget;
    }

    public String getNotes() {
        return notes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public AttestationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AttestationSlotStatus.APPROVED || next == AttestationSlotStatus.REJECTED;
            }
            case APPROVED -> {
                return next == AttestationSlotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AttestationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "attestation slot", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) limit - budget) * 100.0) / 100.0;
    }

    public AttestationSlot copy() {
        return new AttestationSlot(code, name, bookingDate, limit, budget, notes, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
