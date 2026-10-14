package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.text.Text;

/** A lenient validation adjustment as the validation team keeps it. */
public final class LenientValidationAdjustment {
    private String code;
    private final String name;
    private String timezone;
    private final String unit;
    private int version;
    private final String costCenter;
    private final double discount;
    private double amount;
    private LenientValidationAdjustmentStatus status;

    public LenientValidationAdjustment(
            String code,
            String name,
            String timezone,
            String unit,
            int version,
            String costCenter,
            double discount,
            double amount,
            LenientValidationAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.unit = unit;
        this.version = version;
        this.costCenter = costCenter;
        this.discount = discount;
        this.amount = amount;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getUnit() {
        return unit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getDiscount() {
        return discount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LenientValidationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(LenientValidationAdjustmentStatus status) {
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

    public boolean canMoveTo(LenientValidationAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LenientValidationAdjustmentStatus.READY;
            }
            case WARMING -> {
                return next == LenientValidationAdjustmentStatus.DRAINING || next == LenientValidationAdjustmentStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LenientValidationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient validation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) version - amount) * 100.0) / 100.0;
    }

    public LenientValidationAdjustment copy() {
        return new LenientValidationAdjustment(
                code,
                name,
                timezone,
                unit,
                version,
                costCenter,
                discount,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
