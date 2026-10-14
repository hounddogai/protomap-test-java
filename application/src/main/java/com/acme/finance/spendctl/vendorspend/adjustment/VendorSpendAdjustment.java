package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.text.Text;

/** A vendor spend adjustment. Its code is unique within a tenant. */
public final class VendorSpendAdjustment {
    private String code;
    private String title;
    private final String fiscalPeriod;
    private final int bookingDate;
    private final double floorValue;
    private int priority;
    private int expiresAt;
    private VendorSpendAdjustmentStatus status;

    public VendorSpendAdjustment(
            String code,
            String title,
            String fiscalPeriod,
            int bookingDate,
            double floorValue,
            int priority,
            int expiresAt,
            VendorSpendAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.bookingDate = bookingDate;
        this.floorValue = floorValue;
        this.priority = priority;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public VendorSpendAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendAdjustmentStatus status) {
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

    public boolean canMoveTo(VendorSpendAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round((double) expiresAt * (double) priority * 100.0) / 100.0;
    }

    public VendorSpendAdjustment copy() {
        return new VendorSpendAdjustment(
                code,
                title,
                fiscalPeriod,
                bookingDate,
                floorValue,
                priority,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
