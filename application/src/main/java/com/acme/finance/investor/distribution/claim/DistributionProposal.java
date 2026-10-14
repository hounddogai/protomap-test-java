package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.text.Text;

/** The record of a distribution proposal and its current status. */
public final class DistributionProposal {
    private final String code;
    private final String name;
    private final String unit;
    private int revision;
    private final double cost;
    private String label;
    private int retries;
    private final String segment;
    private final boolean archived;
    private DistributionProposalStatus status;

    public DistributionProposal(
            String code,
            String name,
            String unit,
            int revision,
            double cost,
            String label,
            int retries,
            String segment,
            boolean archived,
            DistributionProposalStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.revision = revision;
        this.cost = cost;
        this.label = label;
        this.retries = retries;
        this.segment = segment;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCost() {
        return cost;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isArchived() {
        return archived;
    }

    public DistributionProposalStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DistributionProposalStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DistributionProposalStatus.READY || next == DistributionProposalStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) retries + (double) revision) * 100.0) / 100.0;
    }

    public DistributionProposal copy() {
        return new DistributionProposal(code, name, unit, revision, cost, label, retries, segment, archived, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
