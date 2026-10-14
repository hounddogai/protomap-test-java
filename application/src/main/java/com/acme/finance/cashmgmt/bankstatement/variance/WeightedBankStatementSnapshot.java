package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.text.Text;

/** A weighted bank statement snapshot as the bank statement team keeps it. */
public final class WeightedBankStatementSnapshot {
    private String code;
    private final String label;
    private int revision;
    private String counterparty;
    private final int capacity;
    private WeightedBankStatementSnapshotStatus status;

    public WeightedBankStatementSnapshot(
            String code,
            String label,
            int revision,
            String counterparty,
            int capacity,
            WeightedBankStatementSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.counterparty = counterparty;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getCapacity() {
        return capacity;
    }

    public WeightedBankStatementSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedBankStatementSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedBankStatementSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == WeightedBankStatementSnapshotStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == WeightedBankStatementSnapshotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedBankStatementSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted bank statement snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) revision + (double) capacity) * 100.0) / 100.0;
    }

    public WeightedBankStatementSnapshot copy() {
        return new WeightedBankStatementSnapshot(code, label, revision, counterparty, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
