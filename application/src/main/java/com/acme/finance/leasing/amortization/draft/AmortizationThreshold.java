package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.text.Text;

/** A amortization threshold as the amortization team keeps it. */
public final class AmortizationThreshold {
    private final String code;
    private final String name;
    private final int quantity;
    private final double budget;
    private final String checksum;
    private final int capacity;
    private final String entityCode;
    private AmortizationThresholdStatus status;

    public AmortizationThreshold(
            String code,
            String name,
            int quantity,
            double budget,
            String checksum,
            int capacity,
            String entityCode,
            AmortizationThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.budget = budget;
        this.checksum = checksum;
        this.capacity = capacity;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBudget() {
        return budget;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public AmortizationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) capacity - budget) * 100.0) / 100.0;
    }

    public AmortizationThreshold copy() {
        return new AmortizationThreshold(code, name, quantity, budget, checksum, capacity, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
