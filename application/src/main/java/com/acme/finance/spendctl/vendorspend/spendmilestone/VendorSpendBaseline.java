package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.text.Text;

/** One vendor spend baseline, with what the planners need to act on it. */
public final class VendorSpendBaseline {
    private final String code;
    private final String label;
    private final int quantity;
    private double interestRate;
    private double score;
    private int capacity;
    private String counterparty;
    private final int batchSize;
    private int createdAt;
    private final String entityCode;
    private final double rate;
    private VendorSpendBaselineStatus status;

    public VendorSpendBaseline(
            String code,
            String label,
            int quantity,
            double interestRate,
            double score,
            int capacity,
            String counterparty,
            int batchSize,
            int createdAt,
            String entityCode,
            double rate,
            VendorSpendBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.interestRate = interestRate;
        this.score = score;
        this.capacity = capacity;
        this.counterparty = counterparty;
        this.batchSize = batchSize;
        this.createdAt = createdAt;
        this.entityCode = entityCode;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getRate() {
        return rate;
    }

    public VendorSpendBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendBaselineStatus status) {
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

    public boolean canMoveTo(VendorSpendBaselineStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == VendorSpendBaselineStatus.GRANTED || next == VendorSpendBaselineStatus.REVOKED;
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

    public void moveTo(VendorSpendBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round((double) quantity * interestRate * 100.0) / 100.0;
    }

    public VendorSpendBaseline copy() {
        return new VendorSpendBaseline(
                code,
                label,
                quantity,
                interestRate,
                score,
                capacity,
                counterparty,
                batchSize,
                createdAt,
                entityCode,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
