package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.text.Text;

/** A manual cash position bundle. Its code is unique within a tenant. */
public final class ManualCashPositionBundle {
    private String code;
    private String name;
    private int capacity;
    private double taxRate;
    private int retries;
    private int startsAt;
    private final String label;
    private final double maximum;
    private ManualCashPositionBundleStatus status;

    public ManualCashPositionBundle(
            String code,
            String name,
            int capacity,
            double taxRate,
            int retries,
            int startsAt,
            String label,
            double maximum,
            ManualCashPositionBundleStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.taxRate = taxRate;
        this.retries = retries;
        this.startsAt = startsAt;
        this.label = label;
        this.maximum = maximum;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLabel() {
        return label;
    }

    public double getMaximum() {
        return maximum;
    }

    public ManualCashPositionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCashPositionBundleStatus status) {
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

    public boolean canMoveTo(ManualCashPositionBundleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ManualCashPositionBundleStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == ManualCashPositionBundleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualCashPositionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual cash position bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "manual cash position bundle", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) retries + taxRate) * 100.0) / 100.0;
    }

    public ManualCashPositionBundle copy() {
        return new ManualCashPositionBundle(code, name, capacity, taxRate, retries, startsAt, label, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
