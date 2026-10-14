package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.text.Text;

/** The record of a lease proposal and its current status. */
public final class LeaseProposal {
    private final String code;
    private final String name;
    private final int priority;
    private final int graceDays;
    private final String entityCode;
    private final String summary;
    private final double interestRate;
    private final boolean active;
    private final int limit;
    private final String ledgerCode;
    private LeaseProposalStatus status;

    public LeaseProposal(
            String code,
            String name,
            int priority,
            int graceDays,
            String entityCode,
            String summary,
            double interestRate,
            boolean active,
            int limit,
            String ledgerCode,
            LeaseProposalStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.graceDays = graceDays;
        this.entityCode = entityCode;
        this.summary = summary;
        this.interestRate = interestRate;
        this.active = active;
        this.limit = limit;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSummary() {
        return summary;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isActive() {
        return active;
    }

    public int getLimit() {
        return limit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public LeaseProposalStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseProposalStatus status) {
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

    public boolean canMoveTo(LeaseProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LeaseProposalStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LeaseProposalStatus.COMPLETED || next == LeaseProposalStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == LeaseProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LeaseProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lease proposal", code);
    }

    public double weightedExposure() {
        return Math.round(((double) graceDays + (double) limit) * 100.0) / 100.0;
    }

    public LeaseProposal copy() {
        return new LeaseProposal(
                code,
                name,
                priority,
                graceDays,
                entityCode,
                summary,
                interestRate,
                active,
                limit,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
