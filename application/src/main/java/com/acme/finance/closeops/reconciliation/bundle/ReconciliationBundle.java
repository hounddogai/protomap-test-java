package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;

/** A reconciliation bundle as the reconciliation team keeps it. */
public final class ReconciliationBundle {
    private final String code;
    private final String name;
    private final double taxRate;
    private final int windowDays;
    private final double fxRate;
    private ReconciliationBundleStatus status;

    public ReconciliationBundle(
            String code,
            String name,
            double taxRate,
            int windowDays,
            double fxRate,
            ReconciliationBundleStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.windowDays = windowDays;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public ReconciliationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationBundleStatus status) {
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

    public boolean canMoveTo(ReconciliationBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ReconciliationBundleStatus.VALIDATED || next == ReconciliationBundleStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ReconciliationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "reconciliation bundle", code);
    }

    public double effectiveValue() {
        return Math.round(((double) windowDays + taxRate) * 100.0) / 100.0;
    }

    public ReconciliationBundle copy() {
        return new ReconciliationBundle(code, name, taxRate, windowDays, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
