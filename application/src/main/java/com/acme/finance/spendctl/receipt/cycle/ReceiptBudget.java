package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a receipt budget and its current status. */
public final class ReceiptBudget {
    private final String code;
    private String label;
    private final int limit;
    private String unit;
    private final boolean pinned;
    private String phone;
    private double exposure;
    private final int priority;
    private ReceiptBudgetStatus status;

    public ReceiptBudget(
            String code,
            String label,
            int limit,
            String unit,
            boolean pinned,
            String phone,
            double exposure,
            int priority,
            ReceiptBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.unit = unit;
        this.pinned = pinned;
        this.phone = phone;
        this.exposure = exposure;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLimit() {
        return limit;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getPriority() {
        return priority;
    }

    public ReceiptBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptBudgetStatus status) {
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

    public boolean canMoveTo(ReceiptBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReceiptBudgetStatus.GRANTED || next == ReceiptBudgetStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ReceiptBudgetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round(((double) limit + (double) priority) * 100.0) / 100.0;
    }

    public ReceiptBudget copy() {
        return new ReceiptBudget(code, label, limit, unit, pinned, phone, exposure, priority, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
