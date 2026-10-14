package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a validation rollup and its current status. */
public final class ValidationRollup {
    private final String code;
    private String name;
    private int tenorDays;
    private double margin;
    private final double amount;
    private ValidationRollupStatus status;

    public ValidationRollup(
            String code,
            String name,
            int tenorDays,
            double margin,
            double amount,
            ValidationRollupStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.margin = margin;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getAmount() {
        return amount;
    }

    public ValidationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationRollupStatus status) {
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

    public boolean canMoveTo(ValidationRollupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ValidationRollupStatus.WARMING;
            }
            case WARMING -> {
                return next == ValidationRollupStatus.READY || next == ValidationRollupStatus.STOPPED;
            }
            case READY -> {
                return next == ValidationRollupStatus.DRAINING || next == ValidationRollupStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ValidationRollupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ValidationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round((margin + (double) tenorDays) * 100.0) / 100.0;
    }

    public ValidationRollup copy() {
        return new ValidationRollup(code, name, tenorDays, margin, amount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
