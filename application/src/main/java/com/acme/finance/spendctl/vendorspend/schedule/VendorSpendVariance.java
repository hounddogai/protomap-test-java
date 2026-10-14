package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.text.Text;

/** One vendor spend variance, with what the planners need to act on it. */
public final class VendorSpendVariance {
    private final String code;
    private final String name;
    private final int graceDays;
    private final double taxRate;
    private int startsAt;
    private final String phone;
    private VendorSpendVarianceStatus status;

    public VendorSpendVariance(
            String code,
            String name,
            int graceDays,
            double taxRate,
            int startsAt,
            String phone,
            VendorSpendVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.taxRate = taxRate;
        this.startsAt = startsAt;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getPhone() {
        return phone;
    }

    public VendorSpendVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendVarianceStatus status) {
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

    public boolean canMoveTo(VendorSpendVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == VendorSpendVarianceStatus.SCHEDULED || next == VendorSpendVarianceStatus.COMPLETED;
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
                return next == VendorSpendVarianceStatus.COMPLETED || next == VendorSpendVarianceStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) graceDays - (double) startsAt) * 100.0) / 100.0;
    }

    public VendorSpendVariance copy() {
        return new VendorSpendVariance(code, name, graceDays, taxRate, startsAt, phone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
