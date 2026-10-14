package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.text.Text;

/** A vendor spend bundle as the vendor spend team keeps it. */
public final class VendorSpendBundle {
    private final String code;
    private String name;
    private final int quantity;
    private double amount;
    private final double interestRate;
    private final int retries;
    private final String notes;
    private final int graceDays;
    private VendorSpendBundleStatus status;

    public VendorSpendBundle(
            String code,
            String name,
            int quantity,
            double amount,
            double interestRate,
            int retries,
            String notes,
            int graceDays,
            VendorSpendBundleStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.amount = amount;
        this.interestRate = interestRate;
        this.retries = retries;
        this.notes = notes;
        this.graceDays = graceDays;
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

    public int getQuantity() {
        return quantity;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRetries() {
        return retries;
    }

    public String getNotes() {
        return notes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public VendorSpendBundleStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == VendorSpendBundleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveExposure() {
        return Math.round((double) graceDays * interestRate * 100.0) / 100.0;
    }

    public VendorSpendBundle copy() {
        return new VendorSpendBundle(code, name, quantity, amount, interestRate, retries, notes, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
