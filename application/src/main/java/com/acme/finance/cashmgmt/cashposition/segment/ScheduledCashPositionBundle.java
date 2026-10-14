package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;

/** A scheduled cash position bundle as the cash position team keeps it. */
public final class ScheduledCashPositionBundle {
    private final String code;
    private String title;
    private final String invoiceRef;
    private String checksum;
    private final String notes;
    private final String category;
    private final int quantity;
    private ScheduledCashPositionBundleStatus status;

    public ScheduledCashPositionBundle(
            String code,
            String title,
            String invoiceRef,
            String checksum,
            String notes,
            String category,
            int quantity,
            ScheduledCashPositionBundleStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.checksum = checksum;
        this.notes = notes;
        this.category = category;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getNotes() {
        return notes;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public ScheduledCashPositionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCashPositionBundleStatus status) {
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

    public boolean canMoveTo(ScheduledCashPositionBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledCashPositionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled cash position bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public ScheduledCashPositionBundle copy() {
        return new ScheduledCashPositionBundle(code, title, invoiceRef, checksum, notes, category, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
