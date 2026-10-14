package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.text.Text;

/** One rolling remeasurement plan, with what the planners need to act on it. */
public final class RollingRemeasurementPlan {
    private String code;
    private String title;
    private final int quantity;
    private final double interestRate;
    private final double taxRate;
    private double fxRate;
    private final double exposure;
    private final int graceDays;
    private final String ledgerCode;
    private RollingRemeasurementPlanStatus status;

    public RollingRemeasurementPlan(
            String code,
            String title,
            int quantity,
            double interestRate,
            double taxRate,
            double fxRate,
            double exposure,
            int graceDays,
            String ledgerCode,
            RollingRemeasurementPlanStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.interestRate = interestRate;
        this.taxRate = taxRate;
        this.fxRate = fxRate;
        this.exposure = exposure;
        this.graceDays = graceDays;
        this.ledgerCode = ledgerCode;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getExposure() {
        return exposure;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public RollingRemeasurementPlanStatus getStatus() {
        return status;
    }

    public void setStatus(RollingRemeasurementPlanStatus status) {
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

    public boolean canMoveTo(RollingRemeasurementPlanStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RollingRemeasurementPlanStatus.READY;
            }
            case WARMING -> {
                return next == RollingRemeasurementPlanStatus.READY || next == RollingRemeasurementPlanStatus.DRAINING;
            }
            case READY -> {
                return next == RollingRemeasurementPlanStatus.DRAINING;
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

    public void moveTo(RollingRemeasurementPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling remeasurement plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedExposure() {
        return Math.round(exposure * (double) quantity * 100.0) / 100.0;
    }

    public RollingRemeasurementPlan copy() {
        return new RollingRemeasurementPlan(
                code,
                title,
                quantity,
                interestRate,
                taxRate,
                fxRate,
                exposure,
                graceDays,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
