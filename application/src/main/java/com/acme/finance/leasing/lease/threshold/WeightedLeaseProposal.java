package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.text.Text;

/** One weighted lease proposal, with what the planners need to act on it. */
public final class WeightedLeaseProposal {
    private final String code;
    private final String name;
    private final String checksum;
    private int revision;
    private final int limit;
    private final double ceiling;
    private final double budget;
    private final String fiscalPeriod;
    private WeightedLeaseProposalStatus status;

    public WeightedLeaseProposal(
            String code,
            String name,
            String checksum,
            int revision,
            int limit,
            double ceiling,
            double budget,
            String fiscalPeriod,
            WeightedLeaseProposalStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.revision = revision;
        this.limit = limit;
        this.ceiling = ceiling;
        this.budget = budget;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getLimit() {
        return limit;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getBudget() {
        return budget;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public WeightedLeaseProposalStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedLeaseProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedLeaseProposalStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == WeightedLeaseProposalStatus.DONE || next == WeightedLeaseProposalStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == WeightedLeaseProposalStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WeightedLeaseProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted lease proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netValue() {
        return Math.round((double) limit * budget * 100.0) / 100.0;
    }

    public WeightedLeaseProposal copy() {
        return new WeightedLeaseProposal(code, name, checksum, revision, limit, ceiling, budget, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
