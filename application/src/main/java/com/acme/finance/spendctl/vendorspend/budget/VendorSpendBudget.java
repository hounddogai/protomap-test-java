package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.text.Text;

/** A vendor spend budget as the vendor spend team keeps it. */
public final class VendorSpendBudget {
    private String code;
    private String label;
    private double minimum;
    private final String checksum;
    private final int quantity;
    private int revision;
    private double taxRate;
    private VendorSpendBudgetStatus status;

    public VendorSpendBudget(
            String code,
            String label,
            double minimum,
            String checksum,
            int quantity,
            int revision,
            double taxRate,
            VendorSpendBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.checksum = checksum;
        this.quantity = quantity;
        this.revision = revision;
        this.taxRate = taxRate;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public VendorSpendBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendBudgetStatus status) {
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

    public boolean canMoveTo(VendorSpendBudgetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == VendorSpendBudgetStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == VendorSpendBudgetStatus.PUBLISHED || next == VendorSpendBudgetStatus.RETIRED;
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

    public void moveTo(VendorSpendBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "vendor spend budget", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) quantity + (double) revision) * 100.0) / 100.0;
    }

    public VendorSpendBudget copy() {
        return new VendorSpendBudget(code, label, minimum, checksum, quantity, revision, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
