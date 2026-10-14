package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;

/** A tax return proposal. Its code is unique within a tenant. */
public final class TaxReturnProposal {
    private String code;
    private final String name;
    private String counterparty;
    private int sequence;
    private final int quantity;
    private final double interestRate;
    private final String summary;
    private final double budget;
    private final double weight;
    private TaxReturnProposalStatus status;

    public TaxReturnProposal(
            String code,
            String name,
            String counterparty,
            int sequence,
            int quantity,
            double interestRate,
            String summary,
            double budget,
            double weight,
            TaxReturnProposalStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.sequence = sequence;
        this.quantity = quantity;
        this.interestRate = interestRate;
        this.summary = summary;
        this.budget = budget;
        this.weight = weight;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public double getBudget() {
        return budget;
    }

    public double getWeight() {
        return weight;
    }

    public TaxReturnProposalStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnProposalStatus status) {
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

    public boolean canMoveTo(TaxReturnProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == TaxReturnProposalStatus.REVOKED;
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

    public void moveTo(TaxReturnProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedTotal() {
        return Math.round((weight - (double) sequence) * 100.0) / 100.0;
    }

    public TaxReturnProposal copy() {
        return new TaxReturnProposal(
                code,
                name,
                counterparty,
                sequence,
                quantity,
                interestRate,
                summary,
                budget,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
