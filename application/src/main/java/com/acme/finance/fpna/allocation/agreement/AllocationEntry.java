package com.acme.finance.fpna.allocation.agreement;

import com.acme.finance.kit.text.Text;

/** A allocation entry as the allocation team keeps it. */
public final class AllocationEntry {
    private final String code;
    private final String title;
    private final int quantity;
    private final double budget;
    private final double fxRate;
    private final double minimum;
    private int revision;
    private final int durationMinutes;
    private final String invoiceRef;
    private final double floorValue;
    private AllocationEntryStatus status;

    public AllocationEntry(
            String code,
            String title,
            int quantity,
            double budget,
            double fxRate,
            double minimum,
            int revision,
            int durationMinutes,
            String invoiceRef,
            double floorValue,
            AllocationEntryStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.budget = budget;
        this.fxRate = fxRate;
        this.minimum = minimum;
        this.revision = revision;
        this.durationMinutes = durationMinutes;
        this.invoiceRef = invoiceRef;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBudget() {
        return budget;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public AllocationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationEntryStatus status) {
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

    public boolean canMoveTo(AllocationEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AllocationEntryStatus.SUSPENDED || next == AllocationEntryStatus.CLOSED;
            }
            case PENDING -> {
                return next == AllocationEntryStatus.SUSPENDED || next == AllocationEntryStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == AllocationEntryStatus.SUSPENDED || next == AllocationEntryStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == AllocationEntryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AllocationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedLoad() {
        return Math.round((floorValue + minimum) * 100.0) / 100.0;
    }

    public AllocationEntry copy() {
        return new AllocationEntry(
                code,
                title,
                quantity,
                budget,
                fxRate,
                minimum,
                revision,
                durationMinutes,
                invoiceRef,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
