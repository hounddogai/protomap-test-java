package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.text.Text;

/** The record of a vendor spend tier and its current status. */
public final class VendorSpendTier {
    private final String code;
    private final String title;
    private final String country;
    private String name;
    private int windowDays;
    private final String fiscalPeriod;
    private final int quantity;
    private final String ledgerCode;
    private VendorSpendTierStatus status;

    public VendorSpendTier(
            String code,
            String title,
            String country,
            String name,
            int windowDays,
            String fiscalPeriod,
            int quantity,
            String ledgerCode,
            VendorSpendTierStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.name = name;
        this.windowDays = windowDays;
        this.fiscalPeriod = fiscalPeriod;
        this.quantity = quantity;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public VendorSpendTierStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendTierStatus status) {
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

    public boolean canMoveTo(VendorSpendTierStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == VendorSpendTierStatus.REOPENED || next == VendorSpendTierStatus.ARCHIVED;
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
                return next == VendorSpendTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedExposure() {
        return Math.round((double) quantity * (double) windowDays * 100.0) / 100.0;
    }

    public VendorSpendTier copy() {
        return new VendorSpendTier(code, title, country, name, windowDays, fiscalPeriod, quantity, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
