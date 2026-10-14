package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.text.Text;

/** One global reconciliation cycle, with what the planners need to act on it. */
public final class GlobalReconciliationCycle {
    private final String code;
    private final String name;
    private final double discount;
    private int revision;
    private final int graceDays;
    private GlobalReconciliationCycleStatus status;

    public GlobalReconciliationCycle(
            String code,
            String name,
            double discount,
            int revision,
            int graceDays,
            GlobalReconciliationCycleStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.revision = revision;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public GlobalReconciliationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalReconciliationCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalReconciliationCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalReconciliationCycleStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == GlobalReconciliationCycleStatus.SUSPENDED || next == GlobalReconciliationCycleStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalReconciliationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global reconciliation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netTotal() {
        return Math.round((double) revision * discount * 100.0) / 100.0;
    }

    public GlobalReconciliationCycle copy() {
        return new GlobalReconciliationCycle(code, name, discount, revision, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
