package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.text.Text;

/** A primary distribution proposal as the distribution team keeps it. */
public final class PrimaryDistributionProposal {
    private final String code;
    private String title;
    private int valueDate;
    private final double margin;
    private double approvalLimit;
    private final String ledgerCode;
    private PrimaryDistributionProposalStatus status;

    public PrimaryDistributionProposal(
            String code,
            String title,
            int valueDate,
            double margin,
            double approvalLimit,
            String ledgerCode,
            PrimaryDistributionProposalStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.margin = margin;
        this.approvalLimit = approvalLimit;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getMargin() {
        return margin;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public PrimaryDistributionProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryDistributionProposalStatus status) {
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

    public boolean canMoveTo(PrimaryDistributionProposalStatus next) {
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
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PrimaryDistributionProposalStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryDistributionProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary distribution proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedTotal() {
        return Math.round((approvalLimit + margin) * 100.0) / 100.0;
    }

    public PrimaryDistributionProposal copy() {
        return new PrimaryDistributionProposal(code, title, valueDate, margin, approvalLimit, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
