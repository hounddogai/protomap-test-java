package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.text.Text;

/** The record of a plan version item and its current status. */
public final class PlanVersionItem {
    private final String code;
    private final String name;
    private final double maximum;
    private final int bookingDate;
    private final boolean pinned;
    private final double floorValue;
    private final double interestRate;
    private final String invoiceRef;
    private final boolean visible;
    private PlanVersionItemStatus status;

    public PlanVersionItem(
            String code,
            String name,
            double maximum,
            int bookingDate,
            boolean pinned,
            double floorValue,
            double interestRate,
            String invoiceRef,
            boolean visible,
            PlanVersionItemStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.bookingDate = bookingDate;
        this.pinned = pinned;
        this.floorValue = floorValue;
        this.interestRate = interestRate;
        this.invoiceRef = invoiceRef;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isVisible() {
        return visible;
    }

    public PlanVersionItemStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionItemStatus status) {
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

    public boolean canMoveTo(PlanVersionItemStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PlanVersionItemStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveValue() {
        return Math.round(interestRate * floorValue * 100.0) / 100.0;
    }

    public PlanVersionItem copy() {
        return new PlanVersionItem(
                code,
                name,
                maximum,
                bookingDate,
                pinned,
                floorValue,
                interestRate,
                invoiceRef,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
