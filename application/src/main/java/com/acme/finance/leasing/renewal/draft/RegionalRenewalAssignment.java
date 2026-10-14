package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;

/** The record of a regional renewal assignment and its current status. */
public final class RegionalRenewalAssignment {
    private String code;
    private String name;
    private final boolean active;
    private String ownerId;
    private double floorValue;
    private double taxRate;
    private final String phone;
    private final int graceDays;
    private final String reviewer;
    private final int windowDays;
    private RegionalRenewalAssignmentStatus status;

    public RegionalRenewalAssignment(
            String code,
            String name,
            boolean active,
            String ownerId,
            double floorValue,
            double taxRate,
            String phone,
            int graceDays,
            String reviewer,
            int windowDays,
            RegionalRenewalAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.ownerId = ownerId;
        this.floorValue = floorValue;
        this.taxRate = taxRate;
        this.phone = phone;
        this.graceDays = graceDays;
        this.reviewer = reviewer;
        this.windowDays = windowDays;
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

    public boolean isActive() {
        return active;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getPhone() {
        return phone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public RegionalRenewalAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalRenewalAssignmentStatus status) {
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

    public boolean canMoveTo(RegionalRenewalAssignmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RegionalRenewalAssignmentStatus.WARMING || next == RegionalRenewalAssignmentStatus.READY;
            }
            case WARMING -> {
                return next == RegionalRenewalAssignmentStatus.DRAINING;
            }
            case READY -> {
                return next == RegionalRenewalAssignmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RegionalRenewalAssignmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RegionalRenewalAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional renewal assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveVolume() {
        return Math.round(((double) windowDays + floorValue) * 100.0) / 100.0;
    }

    public RegionalRenewalAssignment copy() {
        return new RegionalRenewalAssignment(
                code,
                name,
                active,
                ownerId,
                floorValue,
                taxRate,
                phone,
                graceDays,
                reviewer,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
