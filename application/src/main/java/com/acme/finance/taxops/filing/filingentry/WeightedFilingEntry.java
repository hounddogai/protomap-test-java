package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.text.Text;

/** The record of a weighted filing entry and its current status. */
public final class WeightedFilingEntry {
    private final String code;
    private final String name;
    private final int valueDate;
    private final double discount;
    private final int quantity;
    private final String notes;
    private int expiresAt;
    private final boolean pinned;
    private final String invoiceRef;
    private WeightedFilingEntryStatus status;

    public WeightedFilingEntry(
            String code,
            String name,
            int valueDate,
            double discount,
            int quantity,
            String notes,
            int expiresAt,
            boolean pinned,
            String invoiceRef,
            WeightedFilingEntryStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.discount = discount;
        this.quantity = quantity;
        this.notes = notes;
        this.expiresAt = expiresAt;
        this.pinned = pinned;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getDiscount() {
        return discount;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getNotes() {
        return notes;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public WeightedFilingEntryStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedFilingEntryStatus status) {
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

    public boolean canMoveTo(WeightedFilingEntryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == WeightedFilingEntryStatus.REJECTED;
            }
            case REJECTED -> {
                return next == WeightedFilingEntryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(WeightedFilingEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted filing entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) quantity - (double) valueDate) * 100.0) / 100.0;
    }

    public WeightedFilingEntry copy() {
        return new WeightedFilingEntry(
                code,
                name,
                valueDate,
                discount,
                quantity,
                notes,
                expiresAt,
                pinned,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
