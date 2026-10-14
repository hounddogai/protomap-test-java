package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.text.Text;

/** One reconciliation allocation, with what the planners need to act on it. */
public final class ReconciliationAllocation {
    private final String code;
    private final String name;
    private final int priority;
    private final String notes;
    private final int attempts;
    private ReconciliationAllocationStatus status;

    public ReconciliationAllocation(
            String code,
            String name,
            int priority,
            String notes,
            int attempts,
            ReconciliationAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.notes = notes;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public String getNotes() {
        return notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public ReconciliationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ReconciliationAllocationStatus.REJECTED || next == ReconciliationAllocationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ReconciliationAllocationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((double) attempts * (double) priority * 100.0) / 100.0;
    }

    public ReconciliationAllocation copy() {
        return new ReconciliationAllocation(code, name, priority, notes, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
