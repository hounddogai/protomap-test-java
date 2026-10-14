package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;

/** A vendor spend slot. Its code is unique within a tenant. */
public final class VendorSpendSlot {
    private final String code;
    private final String label;
    private final double principal;
    private final String description;
    private int startsAt;
    private final double fxRate;
    private final String counterparty;
    private final double cost;
    private final double floorValue;
    private final double budget;
    private VendorSpendSlotStatus status;

    public VendorSpendSlot(
            String code,
            String label,
            double principal,
            String description,
            int startsAt,
            double fxRate,
            String counterparty,
            double cost,
            double floorValue,
            double budget,
            VendorSpendSlotStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.description = description;
        this.startsAt = startsAt;
        this.fxRate = fxRate;
        this.counterparty = counterparty;
        this.cost = cost;
        this.floorValue = floorValue;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getDescription() {
        return description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getCost() {
        return cost;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getBudget() {
        return budget;
    }

    public VendorSpendSlotStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendSlotStatus status) {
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

    public boolean canMoveTo(VendorSpendSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == VendorSpendSlotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netTotal() {
        return Math.round((principal + floorValue) * 100.0) / 100.0;
    }

    public VendorSpendSlot copy() {
        return new VendorSpendSlot(
                code,
                label,
                principal,
                description,
                startsAt,
                fxRate,
                counterparty,
                cost,
                floorValue,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
