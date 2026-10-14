package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.text.Text;

/** A vendor spend window as the vendor spend team keeps it. */
public final class VendorSpendWindow {
    private String code;
    private final String title;
    private String costCenter;
    private final int tenorDays;
    private String label;
    private int updatedAt;
    private final String phone;
    private final double exposure;
    private final double budget;
    private final String fiscalPeriod;
    private final double rate;
    private VendorSpendWindowStatus status;

    public VendorSpendWindow(
            String code,
            String title,
            String costCenter,
            int tenorDays,
            String label,
            int updatedAt,
            String phone,
            double exposure,
            double budget,
            String fiscalPeriod,
            double rate,
            VendorSpendWindowStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.tenorDays = tenorDays;
        this.label = label;
        this.updatedAt = updatedAt;
        this.phone = phone;
        this.exposure = exposure;
        this.budget = budget;
        this.fiscalPeriod = fiscalPeriod;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getPhone() {
        return phone;
    }

    public double getExposure() {
        return exposure;
    }

    public double getBudget() {
        return budget;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getRate() {
        return rate;
    }

    public VendorSpendWindowStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendWindowStatus next) {
        switch (status) {
            case IDLE -> {
                return next == VendorSpendWindowStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == VendorSpendWindowStatus.DRAINING || next == VendorSpendWindowStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "vendor spend window", code);
    }

    public double effectiveVolume() {
        return Math.round((double) updatedAt * exposure * 100.0) / 100.0;
    }

    public VendorSpendWindow copy() {
        return new VendorSpendWindow(
                code,
                title,
                costCenter,
                tenorDays,
                label,
                updatedAt,
                phone,
                exposure,
                budget,
                fiscalPeriod,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
