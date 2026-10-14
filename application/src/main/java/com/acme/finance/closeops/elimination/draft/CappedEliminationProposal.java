package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;

/** A capped elimination proposal. Its code is unique within a tenant. */
public final class CappedEliminationProposal {
    private final String code;
    private final String name;
    private final double cost;
    private final int retries;
    private int updatedAt;
    private final double floorValue;
    private final String ownerId;
    private CappedEliminationProposalStatus status;

    public CappedEliminationProposal(
            String code,
            String name,
            double cost,
            int retries,
            int updatedAt,
            double floorValue,
            String ownerId,
            CappedEliminationProposalStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.retries = retries;
        this.updatedAt = updatedAt;
        this.floorValue = floorValue;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public int getRetries() {
        return retries;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public CappedEliminationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(CappedEliminationProposalStatus status) {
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

    public boolean canMoveTo(CappedEliminationProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == CappedEliminationProposalStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == CappedEliminationProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CappedEliminationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped elimination proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netValue() {
        return Math.round(floorValue * (double) updatedAt * 100.0) / 100.0;
    }

    public CappedEliminationProposal copy() {
        return new CappedEliminationProposal(code, name, cost, retries, updatedAt, floorValue, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
