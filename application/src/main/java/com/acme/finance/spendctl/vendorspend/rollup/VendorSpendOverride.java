package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;

/** A vendor spend override as the vendor spend team keeps it. */
public final class VendorSpendOverride {
    private final String code;
    private String name;
    private double floorValue;
    private final String locale;
    private final int windowDays;
    private double weight;
    private String source;
    private final String title;
    private final String currency;
    private final int attempts;
    private final int quantity;
    private VendorSpendOverrideStatus status;

    public VendorSpendOverride(
            String code,
            String name,
            double floorValue,
            String locale,
            int windowDays,
            double weight,
            String source,
            String title,
            String currency,
            int attempts,
            int quantity,
            VendorSpendOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.locale = locale;
        this.windowDays = windowDays;
        this.weight = weight;
        this.source = source;
        this.title = title;
        this.currency = currency;
        this.attempts = attempts;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getLocale() {
        return locale;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getQuantity() {
        return quantity;
    }

    public VendorSpendOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendOverrideStatus status) {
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

    public boolean canMoveTo(VendorSpendOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == VendorSpendOverrideStatus.PENDING || next == VendorSpendOverrideStatus.ACTIVE;
            }
            case PENDING -> {
                return next == VendorSpendOverrideStatus.ACTIVE || next == VendorSpendOverrideStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == VendorSpendOverrideStatus.SUSPENDED || next == VendorSpendOverrideStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == VendorSpendOverrideStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "vendor spend override", code);
    }

    public double effectiveVolume() {
        return Math.round((double) quantity * (double) windowDays * 100.0) / 100.0;
    }

    public VendorSpendOverride copy() {
        return new VendorSpendOverride(
                code,
                name,
                floorValue,
                locale,
                windowDays,
                weight,
                source,
                title,
                currency,
                attempts,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
