package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;

/** A capped amortization reservation. Its code is unique within a tenant. */
public final class CappedAmortizationReservation {
    private final String code;
    private final String label;
    private final int valueDate;
    private double amount;
    private final double floorValue;
    private int capacity;
    private final String phone;
    private String notes;
    private final boolean archived;
    private int updatedAt;
    private final String counterparty;
    private CappedAmortizationReservationStatus status;

    public CappedAmortizationReservation(
            String code,
            String label,
            int valueDate,
            double amount,
            double floorValue,
            int capacity,
            String phone,
            String notes,
            boolean archived,
            int updatedAt,
            String counterparty,
            CappedAmortizationReservationStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.amount = amount;
        this.floorValue = floorValue;
        this.capacity = capacity;
        this.phone = phone;
        this.notes = notes;
        this.archived = archived;
        this.updatedAt = updatedAt;
        this.counterparty = counterparty;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getPhone() {
        return phone;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public CappedAmortizationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAmortizationReservationStatus status) {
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

    public boolean canMoveTo(CappedAmortizationReservationStatus next) {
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
                return next == CappedAmortizationReservationStatus.PUBLISHED || next == CappedAmortizationReservationStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CappedAmortizationReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedAmortizationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped amortization reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "capped amortization reservation", code);
    }

    public double weightedValue() {
        return Math.round(((double) updatedAt - floorValue) * 100.0) / 100.0;
    }

    public CappedAmortizationReservation copy() {
        return new CappedAmortizationReservation(
                code,
                label,
                valueDate,
                amount,
                floorValue,
                capacity,
                phone,
                notes,
                archived,
                updatedAt,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
