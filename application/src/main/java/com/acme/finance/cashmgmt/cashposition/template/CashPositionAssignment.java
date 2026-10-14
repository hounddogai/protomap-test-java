package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.text.Text;

/** The record of a cash position assignment and its current status. */
public final class CashPositionAssignment {
    private String code;
    private String label;
    private final String locale;
    private final double floorValue;
    private String unit;
    private double interestRate;
    private final String phone;
    private int tenorDays;
    private final String name;
    private final String ownerId;
    private CashPositionAssignmentStatus status;

    public CashPositionAssignment(
            String code,
            String label,
            String locale,
            double floorValue,
            String unit,
            double interestRate,
            String phone,
            int tenorDays,
            String name,
            String ownerId,
            CashPositionAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.floorValue = floorValue;
        this.unit = unit;
        this.interestRate = interestRate;
        this.phone = phone;
        this.tenorDays = tenorDays;
        this.name = name;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLocale() {
        return locale;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getPhone() {
        return phone;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public CashPositionAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionAssignmentStatus status) {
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

    public boolean canMoveTo(CashPositionAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CashPositionAssignmentStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CashPositionAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CashPositionAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveVolume() {
        return Math.round(floorValue * (double) tenorDays * 100.0) / 100.0;
    }

    public CashPositionAssignment copy() {
        return new CashPositionAssignment(
                code,
                label,
                locale,
                floorValue,
                unit,
                interestRate,
                phone,
                tenorDays,
                name,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
