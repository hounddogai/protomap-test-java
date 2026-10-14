package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;

/** A capped distribution proposal. Its code is unique within a tenant. */
public final class CappedDistributionProposal {
    private final String code;
    private final String title;
    private final String ledgerCode;
    private final String category;
    private int revision;
    private final double interestRate;
    private final double amount;
    private final String counterparty;
    private CappedDistributionProposalStatus status;

    public CappedDistributionProposal(
            String code,
            String title,
            String ledgerCode,
            String category,
            int revision,
            double interestRate,
            double amount,
            String counterparty,
            CappedDistributionProposalStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.category = category;
        this.revision = revision;
        this.interestRate = interestRate;
        this.amount = amount;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCategory() {
        return category;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getAmount() {
        return amount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public CappedDistributionProposalStatus getStatus() {
        return status;
    }

    public void setStatus(CappedDistributionProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedDistributionProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == CappedDistributionProposalStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == CappedDistributionProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CappedDistributionProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped distribution proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round(amount * interestRate * 100.0) / 100.0;
    }

    public CappedDistributionProposal copy() {
        return new CappedDistributionProposal(
                code,
                title,
                ledgerCode,
                category,
                revision,
                interestRate,
                amount,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
