package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.text.Text;

/** A tax lot record as the tax lot team keeps it. */
public final class TaxLotRecord {
    private String code;
    private final String name;
    private final String checksum;
    private final boolean archived;
    private final String notes;
    private double discount;
    private final int capacity;
    private final boolean active;
    private final int valueDate;
    private TaxLotRecordStatus status;

    public TaxLotRecord(
            String code,
            String name,
            String checksum,
            boolean archived,
            String notes,
            double discount,
            int capacity,
            boolean active,
            int valueDate,
            TaxLotRecordStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.archived = archived;
        this.notes = notes;
        this.discount = discount;
        this.capacity = capacity;
        this.active = active;
        this.valueDate = valueDate;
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

    public String getChecksum() {
        return checksum;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getNotes() {
        return notes;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isActive() {
        return active;
    }

    public int getValueDate() {
        return valueDate;
    }

    public TaxLotRecordStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotRecordStatus status) {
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

    public boolean canMoveTo(TaxLotRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TaxLotRecordStatus.APPROVED;
            }
            case APPROVED -> {
                return next == TaxLotRecordStatus.REJECTED;
            }
            case REJECTED -> {
                return next == TaxLotRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TaxLotRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tax lot record", code);
    }

    public double effectiveTotal() {
        return Math.round((discount + (double) capacity) * 100.0) / 100.0;
    }

    public TaxLotRecord copy() {
        return new TaxLotRecord(code, name, checksum, archived, notes, discount, capacity, active, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
