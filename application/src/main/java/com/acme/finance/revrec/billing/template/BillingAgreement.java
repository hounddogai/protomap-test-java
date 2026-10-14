package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.text.Text;

/** The record of a billing agreement and its current status. */
public final class BillingAgreement {
    private final String code;
    private final String name;
    private double amount;
    private final boolean active;
    private double ceiling;
    private final int attempts;
    private final double interestRate;
    private final int sequence;
    private final double fxRate;
    private BillingAgreementStatus status;

    public BillingAgreement(
            String code,
            String name,
            double amount,
            boolean active,
            double ceiling,
            int attempts,
            double interestRate,
            int sequence,
            double fxRate,
            BillingAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.active = active;
        this.ceiling = ceiling;
        this.attempts = attempts;
        this.interestRate = interestRate;
        this.sequence = sequence;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isActive() {
        return active;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public double getFxRate() {
        return fxRate;
    }

    public BillingAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(BillingAgreementStatus status) {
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

    public boolean canMoveTo(BillingAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "billing agreement", code);
    }

    public double adjustedValue() {
        return Math.round((double) sequence * amount * 100.0) / 100.0;
    }

    public BillingAgreement copy() {
        return new BillingAgreement(
                code,
                name,
                amount,
                active,
                ceiling,
                attempts,
                interestRate,
                sequence,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
