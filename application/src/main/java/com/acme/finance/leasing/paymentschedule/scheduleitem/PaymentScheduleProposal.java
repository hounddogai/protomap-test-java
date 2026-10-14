package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule proposal and its current status. */
public final class PaymentScheduleProposal {
    private final String code;
    private final String label;
    private final double amount;
    private final double taxRate;
    private final int attempts;
    private final double budget;
    private PaymentScheduleProposalStatus status;

    public PaymentScheduleProposal(
            String code,
            String label,
            double amount,
            double taxRate,
            int attempts,
            double budget,
            PaymentScheduleProposalStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.taxRate = taxRate;
        this.attempts = attempts;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getBudget() {
        return budget;
    }

    public PaymentScheduleProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleProposalStatus status) {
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

    public boolean canMoveTo(PaymentScheduleProposalStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PaymentScheduleProposalStatus.PUBLISHED || next == PaymentScheduleProposalStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PaymentScheduleProposalStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PaymentScheduleProposalStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "payment schedule proposal", code);
    }

    public double adjustedExposure() {
        return Math.round((budget + (double) attempts) * 100.0) / 100.0;
    }

    public PaymentScheduleProposal copy() {
        return new PaymentScheduleProposal(code, label, amount, taxRate, attempts, budget, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
