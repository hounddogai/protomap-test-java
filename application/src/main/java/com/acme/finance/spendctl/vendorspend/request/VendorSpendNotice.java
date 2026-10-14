package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.text.Text;

/** The record of a vendor spend notice and its current status. */
public final class VendorSpendNotice {
    private final String code;
    private final String label;
    private final String name;
    private int createdAt;
    private final boolean active;
    private final String ledgerCode;
    private final String currency;
    private final int windowDays;
    private final String title;
    private final double floorValue;
    private VendorSpendNoticeStatus status;

    public VendorSpendNotice(
            String code,
            String label,
            String name,
            int createdAt,
            boolean active,
            String ledgerCode,
            String currency,
            int windowDays,
            String title,
            double floorValue,
            VendorSpendNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.createdAt = createdAt;
        this.active = active;
        this.ledgerCode = ledgerCode;
        this.currency = currency;
        this.windowDays = windowDays;
        this.title = title;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCurrency() {
        return currency;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public VendorSpendNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendNoticeStatus status) {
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

    public boolean canMoveTo(VendorSpendNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == VendorSpendNoticeStatus.RESOLVED || next == VendorSpendNoticeStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == VendorSpendNoticeStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) windowDays - (double) createdAt) * 100.0) / 100.0;
    }

    public VendorSpendNotice copy() {
        return new VendorSpendNotice(
                code,
                label,
                name,
                createdAt,
                active,
                ledgerCode,
                currency,
                windowDays,
                title,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
