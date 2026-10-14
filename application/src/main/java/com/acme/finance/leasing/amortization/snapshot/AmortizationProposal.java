package com.acme.finance.leasing.amortization.snapshot;

import com.acme.finance.kit.text.Text;

/** One amortization proposal, with what the planners need to act on it. */
public final class AmortizationProposal {
    private String code;
    private final String label;
    private String summary;
    private final double interestRate;
    private String channel;
    private final String fiscalPeriod;
    private final boolean approved;
    private final int priority;
    private final double principal;
    private AmortizationProposalStatus status;

    public AmortizationProposal(
            String code,
            String label,
            String summary,
            double interestRate,
            String channel,
            String fiscalPeriod,
            boolean approved,
            int priority,
            double principal,
            AmortizationProposalStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.interestRate = interestRate;
        this.channel = channel;
        this.fiscalPeriod = fiscalPeriod;
        this.approved = approved;
        this.priority = priority;
        this.principal = principal;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getPriority() {
        return priority;
    }

    public double getPrincipal() {
        return principal;
    }

    public AmortizationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationProposalStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AmortizationProposalStatus.SUSPENDED || next == AmortizationProposalStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == AmortizationProposalStatus.SUSPENDED || next == AmortizationProposalStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "amortization proposal", code);
    }

    public double netExposure() {
        return Math.round(principal * (double) priority * 100.0) / 100.0;
    }

    public AmortizationProposal copy() {
        return new AmortizationProposal(
                code,
                label,
                summary,
                interestRate,
                channel,
                fiscalPeriod,
                approved,
                priority,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
