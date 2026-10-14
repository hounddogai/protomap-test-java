package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a lease mapping and its current status. */
public final class LeaseMapping {
    private final String code;
    private final String name;
    private final int graceDays;
    private final double cost;
    private final boolean approved;
    private final double discount;
    private LeaseMappingStatus status;

    public LeaseMapping(
            String code,
            String name,
            int graceDays,
            double cost,
            boolean approved,
            double discount,
            LeaseMappingStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.cost = cost;
        this.approved = approved;
        this.discount = discount;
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

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getDiscount() {
        return discount;
    }

    public LeaseMappingStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseMappingStatus next) {
        switch (status) {
            case NEW -> {
                return next == LeaseMappingStatus.RUNNING;
            }
            case QUEUED -> {
                return next == LeaseMappingStatus.DONE || next == LeaseMappingStatus.FAILED;
            }
            case RUNNING -> {
                return next == LeaseMappingStatus.DONE;
            }
            case DONE -> {
                return next == LeaseMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LeaseMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lease mapping", code);
    }

    public double projectedLoad() {
        return Math.round((double) graceDays * cost * 100.0) / 100.0;
    }

    public LeaseMapping copy() {
        return new LeaseMapping(code, name, graceDays, cost, approved, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
