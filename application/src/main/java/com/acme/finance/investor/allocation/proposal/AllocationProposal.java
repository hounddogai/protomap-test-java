package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.text.Text;

/** A allocation proposal as the allocation team keeps it. */
public final class AllocationProposal {
    private final String code;
    private final String name;
    private String timezone;
    private double budget;
    private final int durationMinutes;
    private final boolean active;
    private final String costCenter;
    private AllocationProposalStatus status;

    public AllocationProposal(
            String code,
            String name,
            String timezone,
            double budget,
            int durationMinutes,
            boolean active,
            String costCenter,
            AllocationProposalStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.budget = budget;
        this.durationMinutes = durationMinutes;
        this.active = active;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isActive() {
        return active;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public AllocationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationProposalStatus status) {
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

    public boolean canMoveTo(AllocationProposalStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == AllocationProposalStatus.DRAINING;
            }
            case READY -> {
                return next == AllocationProposalStatus.DRAINING || next == AllocationProposalStatus.STOPPED;
            }
            case DRAINING -> {
                return next == AllocationProposalStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AllocationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedVolume() {
        return Math.round((budget + (double) durationMinutes) * 100.0) / 100.0;
    }

    public AllocationProposal copy() {
        return new AllocationProposal(code, name, timezone, budget, durationMinutes, active, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
