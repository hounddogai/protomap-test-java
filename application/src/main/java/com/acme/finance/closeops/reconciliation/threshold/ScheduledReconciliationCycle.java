package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled reconciliation cycle and its current status. */
public final class ScheduledReconciliationCycle {
    private final String code;
    private final String title;
    private final int sequence;
    private int endsAt;
    private final double weight;
    private final String ledgerCode;
    private final double amount;
    private ScheduledReconciliationCycleStatus status;

    public ScheduledReconciliationCycle(
            String code,
            String title,
            int sequence,
            int endsAt,
            double weight,
            String ledgerCode,
            double amount,
            ScheduledReconciliationCycleStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.endsAt = endsAt;
        this.weight = weight;
        this.ledgerCode = ledgerCode;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getWeight() {
        return weight;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getAmount() {
        return amount;
    }

    public ScheduledReconciliationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledReconciliationCycleStatus status) {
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

    public boolean canMoveTo(ScheduledReconciliationCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledReconciliationCycleStatus.APPROVED;
            }
            case APPROVED -> {
                return next == ScheduledReconciliationCycleStatus.REJECTED || next == ScheduledReconciliationCycleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledReconciliationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled reconciliation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) endsAt - (double) sequence) * 100.0) / 100.0;
    }

    public ScheduledReconciliationCycle copy() {
        return new ScheduledReconciliationCycle(code, title, sequence, endsAt, weight, ledgerCode, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
