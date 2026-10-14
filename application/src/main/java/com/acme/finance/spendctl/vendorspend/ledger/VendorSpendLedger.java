package com.acme.finance.spendctl.vendorspend.ledger;

import com.acme.finance.kit.text.Text;

/** A vendor spend ledger as the vendor spend team keeps it. */
public final class VendorSpendLedger {
    private final String code;
    private final String label;
    private final int bookingDate;
    private final int priority;
    private final boolean archived;
    private final double principal;
    private VendorSpendLedgerStatus status;

    public VendorSpendLedger(
            String code,
            String label,
            int bookingDate,
            int priority,
            boolean archived,
            double principal,
            VendorSpendLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.priority = priority;
        this.archived = archived;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getPrincipal() {
        return principal;
    }

    public VendorSpendLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == VendorSpendLedgerStatus.REOPENED || next == VendorSpendLedgerStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == VendorSpendLedgerStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "vendor spend ledger", code);
    }

    public double projectedLoad() {
        return Math.round((double) bookingDate * (double) priority * 100.0) / 100.0;
    }

    public VendorSpendLedger copy() {
        return new VendorSpendLedger(code, label, bookingDate, priority, archived, principal, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
