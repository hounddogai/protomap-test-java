package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.text.Text;

/** A cash position allocation. Its code is unique within a tenant. */
public final class CashPositionAllocation {
    private final String code;
    private final String label;
    private String timezone;
    private final String phone;
    private final String costCenter;
    private final String reviewer;
    private final String unit;
    private int quantity;
    private CashPositionAllocationStatus status;

    public CashPositionAllocation(
            String code,
            String label,
            String timezone,
            String phone,
            String costCenter,
            String reviewer,
            String unit,
            int quantity,
            CashPositionAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.phone = phone;
        this.costCenter = costCenter;
        this.reviewer = reviewer;
        this.unit = unit;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getPhone() {
        return phone;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getUnit() {
        return unit;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public CashPositionAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionAllocationStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public CashPositionAllocation copy() {
        return new CashPositionAllocation(code, label, timezone, phone, costCenter, reviewer, unit, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
