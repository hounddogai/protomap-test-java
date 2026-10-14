package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.text.Text;

/** The record of a vendor spend plan and its current status. */
public final class VendorSpendPlan {
    private final String code;
    private final String name;
    private int version;
    private final double ratio;
    private final int graceDays;
    private final String unit;
    private final int windowDays;
    private VendorSpendPlanStatus status;

    public VendorSpendPlan(
            String code,
            String name,
            int version,
            double ratio,
            int graceDays,
            String unit,
            int windowDays,
            VendorSpendPlanStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.ratio = ratio;
        this.graceDays = graceDays;
        this.unit = unit;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRatio() {
        return ratio;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getUnit() {
        return unit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public VendorSpendPlanStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendPlanStatus status) {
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

    public boolean canMoveTo(VendorSpendPlanStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == VendorSpendPlanStatus.PUBLISHED || next == VendorSpendPlanStatus.RETIRED;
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

    public void moveTo(VendorSpendPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "vendor spend plan", code);
    }

    public double netLoad() {
        return Math.round(((double) graceDays - ratio) * 100.0) / 100.0;
    }

    public VendorSpendPlan copy() {
        return new VendorSpendPlan(code, name, version, ratio, graceDays, unit, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
