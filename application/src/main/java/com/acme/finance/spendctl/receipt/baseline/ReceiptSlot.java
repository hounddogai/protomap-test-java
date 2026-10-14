package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a receipt slot and its current status. */
public final class ReceiptSlot {
    private final String code;
    private String label;
    private double exposure;
    private final int priority;
    private final double taxRate;
    private final boolean pinned;
    private int bookingDate;
    private final String description;
    private final int windowDays;
    private String externalRef;
    private final double score;
    private ReceiptSlotStatus status;

    public ReceiptSlot(
            String code,
            String label,
            double exposure,
            int priority,
            double taxRate,
            boolean pinned,
            int bookingDate,
            String description,
            int windowDays,
            String externalRef,
            double score,
            ReceiptSlotStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.priority = priority;
        this.taxRate = taxRate;
        this.pinned = pinned;
        this.bookingDate = bookingDate;
        this.description = description;
        this.windowDays = windowDays;
        this.externalRef = externalRef;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getPriority() {
        return priority;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getDescription() {
        return description;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getScore() {
        return score;
    }

    public ReceiptSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReceiptSlotStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ReceiptSlotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "receipt slot", code);
    }

    public double netValue() {
        return Math.round(((double) windowDays - taxRate) * 100.0) / 100.0;
    }

    public ReceiptSlot copy() {
        return new ReceiptSlot(
                code,
                label,
                exposure,
                priority,
                taxRate,
                pinned,
                bookingDate,
                description,
                windowDays,
                externalRef,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
