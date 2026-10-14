package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.text.Text;

/** A purchase card slot as the purchase card team keeps it. */
public final class PurchaseCardSlot {
    private final String code;
    private String title;
    private final double taxRate;
    private final boolean visible;
    private int createdAt;
    private int bookingDate;
    private PurchaseCardSlotStatus status;

    public PurchaseCardSlot(
            String code,
            String title,
            double taxRate,
            boolean visible,
            int createdAt,
            int bookingDate,
            PurchaseCardSlotStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.visible = visible;
        this.createdAt = createdAt;
        this.bookingDate = bookingDate;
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

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public PurchaseCardSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardSlotStatus status) {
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

    public boolean canMoveTo(PurchaseCardSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PurchaseCardSlotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PurchaseCardSlotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveValue() {
        return Math.round((taxRate + (double) bookingDate) * 100.0) / 100.0;
    }

    public PurchaseCardSlot copy() {
        return new PurchaseCardSlot(code, title, taxRate, visible, createdAt, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
