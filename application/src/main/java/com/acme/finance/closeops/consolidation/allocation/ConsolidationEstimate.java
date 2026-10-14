package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation estimate and its current status. */
public final class ConsolidationEstimate {
    private final String code;
    private final String name;
    private final double principal;
    private final double budget;
    private final double floorValue;
    private final double ceiling;
    private ConsolidationEstimateStatus status;

    public ConsolidationEstimate(
            String code,
            String name,
            double principal,
            double budget,
            double floorValue,
            double ceiling,
            ConsolidationEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.budget = budget;
        this.floorValue = floorValue;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getBudget() {
        return budget;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ConsolidationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationEstimateStatus status) {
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

    public boolean canMoveTo(ConsolidationEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ConsolidationEstimateStatus.COMPLETED || next == ConsolidationEstimateStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netVolume() {
        return Math.round((floorValue - principal) * 100.0) / 100.0;
    }

    public ConsolidationEstimate copy() {
        return new ConsolidationEstimate(code, name, principal, budget, floorValue, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
