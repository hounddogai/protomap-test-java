package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.text.Text;

/** A vendor spend rule as the vendor spend team keeps it. */
public final class VendorSpendRule {
    private String code;
    private String name;
    private final double interestRate;
    private double taxRate;
    private int revision;
    private VendorSpendRuleStatus status;

    public VendorSpendRule(
            String code,
            String name,
            double interestRate,
            double taxRate,
            int revision,
            VendorSpendRuleStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.taxRate = taxRate;
        this.revision = revision;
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

    public double getInterestRate() {
        return interestRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public VendorSpendRuleStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendRuleStatus status) {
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

    public boolean canMoveTo(VendorSpendRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == VendorSpendRuleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedLoad() {
        return Math.round(taxRate * interestRate * 100.0) / 100.0;
    }

    public VendorSpendRule copy() {
        return new VendorSpendRule(code, name, interestRate, taxRate, revision, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
