package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.text.Text;

/** One legacy amortization policy, with what the planners need to act on it. */
public final class LegacyAmortizationPolicy {
    private String code;
    private String label;
    private final double budget;
    private double amount;
    private final String invoiceRef;
    private String ownerId;
    private final double interestRate;
    private final int capacity;
    private int expiresAt;
    private LegacyAmortizationPolicyStatus status;

    public LegacyAmortizationPolicy(
            String code,
            String label,
            double budget,
            double amount,
            String invoiceRef,
            String ownerId,
            double interestRate,
            int capacity,
            int expiresAt,
            LegacyAmortizationPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.amount = amount;
        this.invoiceRef = invoiceRef;
        this.ownerId = ownerId;
        this.interestRate = interestRate;
        this.capacity = capacity;
        this.expiresAt = expiresAt;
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

    public double getBudget() {
        return budget;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public LegacyAmortizationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAmortizationPolicyStatus status) {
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

    public boolean canMoveTo(LegacyAmortizationPolicyStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LegacyAmortizationPolicyStatus.VALIDATED || next == LegacyAmortizationPolicyStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LegacyAmortizationPolicyStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyAmortizationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy amortization policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) expiresAt - budget) * 100.0) / 100.0;
    }

    public LegacyAmortizationPolicy copy() {
        return new LegacyAmortizationPolicy(
                code,
                label,
                budget,
                amount,
                invoiceRef,
                ownerId,
                interestRate,
                capacity,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
