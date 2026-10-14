package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.text.Text;

/** A limit breach proposal. Its code is unique within a tenant. */
public final class LimitBreachProposal {
    private final String code;
    private final String name;
    private int revision;
    private final int priority;
    private final String region;
    private final boolean archived;
    private LimitBreachProposalStatus status;

    public LimitBreachProposal(
            String code,
            String name,
            int revision,
            int priority,
            String region,
            boolean archived,
            LimitBreachProposalStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.priority = priority;
        this.region = region;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getPriority() {
        return priority;
    }

    public String getRegion() {
        return region;
    }

    public boolean isArchived() {
        return archived;
    }

    public LimitBreachProposalStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachProposalStatus status) {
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

    public boolean canMoveTo(LimitBreachProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LimitBreachProposalStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LimitBreachProposalStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == LimitBreachProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "limit breach proposal", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) priority - (double) revision) * 100.0) / 100.0;
    }

    public LimitBreachProposal copy() {
        return new LimitBreachProposal(code, name, revision, priority, region, archived, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
