package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;

/** A vendor spend rollup as the vendor spend team keeps it. */
public final class VendorSpendRollup {
    private String code;
    private final String name;
    private final String country;
    private String title;
    private int capacity;
    private final String description;
    private int windowDays;
    private final double minimum;
    private VendorSpendRollupStatus status;

    public VendorSpendRollup(
            String code,
            String name,
            String country,
            String title,
            int capacity,
            String description,
            int windowDays,
            double minimum,
            VendorSpendRollupStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.title = title;
        this.capacity = capacity;
        this.description = description;
        this.windowDays = windowDays;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getDescription() {
        return description;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public VendorSpendRollupStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendRollupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == VendorSpendRollupStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == VendorSpendRollupStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((double) capacity * minimum * 100.0) / 100.0;
    }

    public VendorSpendRollup copy() {
        return new VendorSpendRollup(code, name, country, title, capacity, description, windowDays, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
