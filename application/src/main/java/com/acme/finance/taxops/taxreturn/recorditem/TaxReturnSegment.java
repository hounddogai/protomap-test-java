package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a tax return segment and its current status. */
public final class TaxReturnSegment {
    private final String code;
    private final String name;
    private final String entityCode;
    private final double cost;
    private final double budget;
    private final String externalRef;
    private final boolean approved;
    private TaxReturnSegmentStatus status;

    public TaxReturnSegment(
            String code,
            String name,
            String entityCode,
            double cost,
            double budget,
            String externalRef,
            boolean approved,
            TaxReturnSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.cost = cost;
        this.budget = budget;
        this.externalRef = externalRef;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCost() {
        return cost;
    }

    public double getBudget() {
        return budget;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isApproved() {
        return approved;
    }

    public TaxReturnSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnSegmentStatus status) {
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

    public boolean canMoveTo(TaxReturnSegmentStatus next) {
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
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == TaxReturnSegmentStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == TaxReturnSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netValue() {
        return Math.round((budget - cost) * 100.0) / 100.0;
    }

    public TaxReturnSegment copy() {
        return new TaxReturnSegment(code, name, entityCode, cost, budget, externalRef, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
