package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.text.Text;

/** The record of a period close allocation and its current status. */
public final class PeriodCloseAllocation {
    private final String code;
    private final String label;
    private final int retries;
    private final String ledgerCode;
    private final int attempts;
    private PeriodCloseAllocationStatus status;

    public PeriodCloseAllocation(
            String code,
            String label,
            int retries,
            String ledgerCode,
            int attempts,
            PeriodCloseAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.ledgerCode = ledgerCode;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public PeriodCloseAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseAllocationStatus status) {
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

    public boolean canMoveTo(PeriodCloseAllocationStatus next) {
        switch (status) {
            case NEW -> {
                return next == PeriodCloseAllocationStatus.DONE || next == PeriodCloseAllocationStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PeriodCloseAllocationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedVolume() {
        return Math.round(((double) retries + (double) attempts) * 100.0) / 100.0;
    }

    public PeriodCloseAllocation copy() {
        return new PeriodCloseAllocation(code, label, retries, ledgerCode, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
