package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.text.Text;

/** A rolling performance obligation threshold. Its code is unique within a tenant. */
public final class RollingPerformanceObligationThreshold {
    private String code;
    private String label;
    private final boolean active;
    private final double interestRate;
    private final boolean pinned;
    private final int sequence;
    private double discount;
    private double budget;
    private final String phone;
    private final int capacity;
    private final double ceiling;
    private RollingPerformanceObligationThresholdStatus status;

    public RollingPerformanceObligationThreshold(
            String code,
            String label,
            boolean active,
            double interestRate,
            boolean pinned,
            int sequence,
            double discount,
            double budget,
            String phone,
            int capacity,
            double ceiling,
            RollingPerformanceObligationThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.interestRate = interestRate;
        this.pinned = pinned;
        this.sequence = sequence;
        this.discount = discount;
        this.budget = budget;
        this.phone = phone;
        this.capacity = capacity;
        this.ceiling = ceiling;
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

    public boolean isActive() {
        return active;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getSequence() {
        return sequence;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getPhone() {
        return phone;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public RollingPerformanceObligationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(RollingPerformanceObligationThresholdStatus status) {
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

    public boolean canMoveTo(RollingPerformanceObligationThresholdStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RollingPerformanceObligationThresholdStatus.PUBLISHED || next == RollingPerformanceObligationThresholdStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingPerformanceObligationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling performance obligation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "rolling performance obligation threshold", code);
    }

    public double adjustedTotal() {
        return Math.round(interestRate * (double) sequence * 100.0) / 100.0;
    }

    public RollingPerformanceObligationThreshold copy() {
        return new RollingPerformanceObligationThreshold(
                code,
                label,
                active,
                interestRate,
                pinned,
                sequence,
                discount,
                budget,
                phone,
                capacity,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
