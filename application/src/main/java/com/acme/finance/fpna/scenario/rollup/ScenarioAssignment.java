package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.text.Text;

/** A scenario assignment as the scenario team keeps it. */
public final class ScenarioAssignment {
    private final String code;
    private final String name;
    private final double cost;
    private final double rate;
    private final int quantity;
    private ScenarioAssignmentStatus status;

    public ScenarioAssignment(
            String code,
            String name,
            double cost,
            double rate,
            int quantity,
            ScenarioAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.rate = rate;
        this.quantity = quantity;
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

    public double getRate() {
        return rate;
    }

    public int getQuantity() {
        return quantity;
    }

    public ScenarioAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioAssignmentStatus status) {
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

    public boolean canMoveTo(ScenarioAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScenarioAssignmentStatus.RUNNING || next == ScenarioAssignmentStatus.FAILED;
            }
            case QUEUED -> {
                return next == ScenarioAssignmentStatus.RUNNING || next == ScenarioAssignmentStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scenario assignment", code);
    }

    public double netTotal() {
        return Math.round(cost * (double) quantity * 100.0) / 100.0;
    }

    public ScenarioAssignment copy() {
        return new ScenarioAssignment(code, name, cost, rate, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
