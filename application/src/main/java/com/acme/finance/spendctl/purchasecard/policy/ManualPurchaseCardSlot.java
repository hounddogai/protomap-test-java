package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.text.Text;

/** A manual purchase card slot. Its code is unique within a tenant. */
public final class ManualPurchaseCardSlot {
    private String code;
    private final String label;
    private final int bookingDate;
    private final String contactEmail;
    private double rate;
    private String entityCode;
    private ManualPurchaseCardSlotStatus status;

    public ManualPurchaseCardSlot(
            String code,
            String label,
            int bookingDate,
            String contactEmail,
            double rate,
            String entityCode,
            ManualPurchaseCardSlotStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.contactEmail = contactEmail;
        this.rate = rate;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public ManualPurchaseCardSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPurchaseCardSlotStatus status) {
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

    public boolean canMoveTo(ManualPurchaseCardSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ManualPurchaseCardSlotStatus.IN_PROGRESS;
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
                return next == ManualPurchaseCardSlotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ManualPurchaseCardSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual purchase card slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual purchase card slot", code);
    }

    public double adjustedTotal() {
        return Math.round((rate + (double) bookingDate) * 100.0) / 100.0;
    }

    public ManualPurchaseCardSlot copy() {
        return new ManualPurchaseCardSlot(code, label, bookingDate, contactEmail, rate, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
