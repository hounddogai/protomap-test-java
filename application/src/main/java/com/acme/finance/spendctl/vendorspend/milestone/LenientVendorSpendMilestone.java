package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.text.Text;

/** A lenient vendor spend milestone. Its code is unique within a tenant. */
public final class LenientVendorSpendMilestone {
    private String code;
    private final String name;
    private final int windowDays;
    private final String reviewer;
    private final double interestRate;
    private final double discount;
    private final int retries;
    private final double taxRate;
    private String unit;
    private LenientVendorSpendMilestoneStatus status;

    public LenientVendorSpendMilestone(
            String code,
            String name,
            int windowDays,
            String reviewer,
            double interestRate,
            double discount,
            int retries,
            double taxRate,
            String unit,
            LenientVendorSpendMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.reviewer = reviewer;
        this.interestRate = interestRate;
        this.discount = discount;
        this.retries = retries;
        this.taxRate = taxRate;
        this.unit = unit;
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

    public int getWindowDays() {
        return windowDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getDiscount() {
        return discount;
    }

    public int getRetries() {
        return retries;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public LenientVendorSpendMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(LenientVendorSpendMilestoneStatus status) {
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

    public boolean canMoveTo(LenientVendorSpendMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LenientVendorSpendMilestoneStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LenientVendorSpendMilestoneStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientVendorSpendMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient vendor spend milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) windowDays - interestRate) * 100.0) / 100.0;
    }

    public LenientVendorSpendMilestone copy() {
        return new LenientVendorSpendMilestone(
                code,
                name,
                windowDays,
                reviewer,
                interestRate,
                discount,
                retries,
                taxRate,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
