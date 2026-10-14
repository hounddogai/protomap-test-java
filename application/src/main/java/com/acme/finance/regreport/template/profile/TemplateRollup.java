package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.text.Text;

/** A template rollup as the template team keeps it. */
public final class TemplateRollup {
    private final String code;
    private final String label;
    private final String ledgerCode;
    private final int capacity;
    private final int bookingDate;
    private final int graceDays;
    private final String invoiceRef;
    private final double amount;
    private final String notes;
    private int endsAt;
    private final int updatedAt;
    private TemplateRollupStatus status;

    public TemplateRollup(
            String code,
            String label,
            String ledgerCode,
            int capacity,
            int bookingDate,
            int graceDays,
            String invoiceRef,
            double amount,
            String notes,
            int endsAt,
            int updatedAt,
            TemplateRollupStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.capacity = capacity;
        this.bookingDate = bookingDate;
        this.graceDays = graceDays;
        this.invoiceRef = invoiceRef;
        this.amount = amount;
        this.notes = notes;
        this.endsAt = endsAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getAmount() {
        return amount;
    }

    public String getNotes() {
        return notes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public TemplateRollupStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateRollupStatus status) {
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

    public boolean canMoveTo(TemplateRollupStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TemplateRollupStatus.REJECTED;
            }
            case APPROVED -> {
                return next == TemplateRollupStatus.REJECTED || next == TemplateRollupStatus.WITHDRAWN;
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

    public void moveTo(TemplateRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "template rollup", code);
    }

    public double projectedExposure() {
        return Math.round((double) updatedAt * (double) capacity * 100.0) / 100.0;
    }

    public TemplateRollup copy() {
        return new TemplateRollup(
                code,
                label,
                ledgerCode,
                capacity,
                bookingDate,
                graceDays,
                invoiceRef,
                amount,
                notes,
                endsAt,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
