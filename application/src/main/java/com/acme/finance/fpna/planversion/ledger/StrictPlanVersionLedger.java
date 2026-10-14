package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.text.Text;

/** The record of a strict plan version ledger and its current status. */
public final class StrictPlanVersionLedger {
    private String code;
    private String title;
    private final boolean pinned;
    private final int priority;
    private final int attempts;
    private StrictPlanVersionLedgerStatus status;

    public StrictPlanVersionLedger(
            String code,
            String title,
            boolean pinned,
            int priority,
            int attempts,
            StrictPlanVersionLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.priority = priority;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getPriority() {
        return priority;
    }

    public int getAttempts() {
        return attempts;
    }

    public StrictPlanVersionLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPlanVersionLedgerStatus status) {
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

    public boolean canMoveTo(StrictPlanVersionLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictPlanVersionLedgerStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == StrictPlanVersionLedgerStatus.DRAINING || next == StrictPlanVersionLedgerStatus.STOPPED;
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

    public void moveTo(StrictPlanVersionLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict plan version ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) attempts - (double) priority) * 100.0) / 100.0;
    }

    public StrictPlanVersionLedger copy() {
        return new StrictPlanVersionLedger(code, title, pinned, priority, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
