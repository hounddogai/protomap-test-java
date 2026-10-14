package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.text.Text;

/** The record of a sweep plan and its current status. */
public final class SweepPlan {
    private final String code;
    private final String name;
    private final String ledgerCode;
    private final double cost;
    private final boolean archived;
    private SweepPlanStatus status;

    public SweepPlan(
            String code,
            String name,
            String ledgerCode,
            double cost,
            boolean archived,
            SweepPlanStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.cost = cost;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getCost() {
        return cost;
    }

    public boolean isArchived() {
        return archived;
    }

    public SweepPlanStatus getStatus() {
        return status;
    }

    public void setStatus(SweepPlanStatus status) {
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

    public boolean canMoveTo(SweepPlanStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SweepPlanStatus.COMPLETED;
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

    public void moveTo(SweepPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "sweep plan", code);
    }

    public double measuredValue() {
        return cost;
    }

    public SweepPlan copy() {
        return new SweepPlan(code, name, ledgerCode, cost, archived, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
