package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.text.Text;

/** The record of a fallback reconciliation group and its current status. */
public final class FallbackReconciliationGroup {
    private final String code;
    private final String name;
    private final String checksum;
    private final int quantity;
    private final double fxRate;
    private final String unit;
    private FallbackReconciliationGroupStatus status;

    public FallbackReconciliationGroup(
            String code,
            String name,
            String checksum,
            int quantity,
            double fxRate,
            String unit,
            FallbackReconciliationGroupStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.quantity = quantity;
        this.fxRate = fxRate;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getUnit() {
        return unit;
    }

    public FallbackReconciliationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackReconciliationGroupStatus status) {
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

    public boolean canMoveTo(FallbackReconciliationGroupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FallbackReconciliationGroupStatus.VALIDATED || next == FallbackReconciliationGroupStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == FallbackReconciliationGroupStatus.PUBLISHED || next == FallbackReconciliationGroupStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == FallbackReconciliationGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackReconciliationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback reconciliation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round(fxRate * (double) quantity * 100.0) / 100.0;
    }

    public FallbackReconciliationGroup copy() {
        return new FallbackReconciliationGroup(code, name, checksum, quantity, fxRate, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
