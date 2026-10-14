package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.text.Text;

/** A reconciliation baseline. Its code is unique within a tenant. */
public final class ReconciliationBaseline {
    private String code;
    private final String name;
    private int endsAt;
    private double floorValue;
    private final boolean visible;
    private double budget;
    private ReconciliationBaselineStatus status;

    public ReconciliationBaseline(
            String code,
            String name,
            int endsAt,
            double floorValue,
            boolean visible,
            double budget,
            ReconciliationBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.floorValue = floorValue;
        this.visible = visible;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public ReconciliationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationBaselineStatus status) {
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

    public boolean canMoveTo(ReconciliationBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ReconciliationBaselineStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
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

    public void moveTo(ReconciliationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round(((double) endsAt + floorValue) * 100.0) / 100.0;
    }

    public ReconciliationBaseline copy() {
        return new ReconciliationBaseline(code, name, endsAt, floorValue, visible, budget, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
