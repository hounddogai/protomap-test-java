package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.text.Text;

/** The record of a pending bank statement rollup and its current status. */
public final class PendingBankStatementRollup {
    private final String code;
    private final String label;
    private final int batchSize;
    private final double cost;
    private final String costCenter;
    private PendingBankStatementRollupStatus status;

    public PendingBankStatementRollup(
            String code,
            String label,
            int batchSize,
            double cost,
            String costCenter,
            PendingBankStatementRollupStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.cost = cost;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getCost() {
        return cost;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public PendingBankStatementRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PendingBankStatementRollupStatus status) {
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

    public boolean canMoveTo(PendingBankStatementRollupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingBankStatementRollupStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PendingBankStatementRollupStatus.DRAINING || next == PendingBankStatementRollupStatus.STOPPED;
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

    public void moveTo(PendingBankStatementRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending bank statement rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedTotal() {
        return Math.round((double) batchSize * cost * 100.0) / 100.0;
    }

    public PendingBankStatementRollup copy() {
        return new PendingBankStatementRollup(code, label, batchSize, cost, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
