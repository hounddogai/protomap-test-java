package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a lenient withholding plan and its current status. */
public final class LenientWithholdingPlan {
    private final String code;
    private final String name;
    private final double discount;
    private final boolean visible;
    private double floorValue;
    private String unit;
    private final String description;
    private LenientWithholdingPlanStatus status;

    public LenientWithholdingPlan(
            String code,
            String name,
            double discount,
            boolean visible,
            double floorValue,
            String unit,
            String description,
            LenientWithholdingPlanStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.visible = visible;
        this.floorValue = floorValue;
        this.unit = unit;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getDescription() {
        return description;
    }

    public LenientWithholdingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(LenientWithholdingPlanStatus status) {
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

    public boolean canMoveTo(LenientWithholdingPlanStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LenientWithholdingPlanStatus.RUNNING || next == LenientWithholdingPlanStatus.FAILED;
            }
            case RUNNING -> {
                return next == LenientWithholdingPlanStatus.FAILED;
            }
            case DONE -> {
                return next == LenientWithholdingPlanStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientWithholdingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient withholding plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round((floorValue - discount) * 100.0) / 100.0;
    }

    public LenientWithholdingPlan copy() {
        return new LenientWithholdingPlan(code, name, discount, visible, floorValue, unit, description, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
