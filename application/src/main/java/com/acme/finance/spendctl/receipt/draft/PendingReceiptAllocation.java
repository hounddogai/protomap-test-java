package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.text.Text;

/** A pending receipt allocation as the receipt team keeps it. */
public final class PendingReceiptAllocation {
    private final String code;
    private final String title;
    private final int graceDays;
    private final double taxRate;
    private final String source;
    private final int tenorDays;
    private PendingReceiptAllocationStatus status;

    public PendingReceiptAllocation(
            String code,
            String title,
            int graceDays,
            double taxRate,
            String source,
            int tenorDays,
            PendingReceiptAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.taxRate = taxRate;
        this.source = source;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSource() {
        return source;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public PendingReceiptAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PendingReceiptAllocationStatus status) {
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

    public boolean canMoveTo(PendingReceiptAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PendingReceiptAllocationStatus.ACTIVE || next == PendingReceiptAllocationStatus.CLOSED;
            }
            case PENDING -> {
                return next == PendingReceiptAllocationStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PendingReceiptAllocationStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PendingReceiptAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending receipt allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedTotal() {
        return Math.round((taxRate - (double) tenorDays) * 100.0) / 100.0;
    }

    public PendingReceiptAllocation copy() {
        return new PendingReceiptAllocation(code, title, graceDays, taxRate, source, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
