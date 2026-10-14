package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled period close allocation and its current status. */
public final class ScheduledPeriodCloseAllocation {
    private String code;
    private String label;
    private final String ledgerCode;
    private final double fxRate;
    private final double floorValue;
    private ScheduledPeriodCloseAllocationStatus status;

    public ScheduledPeriodCloseAllocation(
            String code,
            String label,
            String ledgerCode,
            double fxRate,
            double floorValue,
            ScheduledPeriodCloseAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.fxRate = fxRate;
        this.floorValue = floorValue;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ScheduledPeriodCloseAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPeriodCloseAllocationStatus status) {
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

    public boolean canMoveTo(ScheduledPeriodCloseAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ScheduledPeriodCloseAllocationStatus.ACTIVE || next == ScheduledPeriodCloseAllocationStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == ScheduledPeriodCloseAllocationStatus.SUSPENDED;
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

    public void moveTo(ScheduledPeriodCloseAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled period close allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netLoad() {
        return Math.round((floorValue - fxRate) * 100.0) / 100.0;
    }

    public ScheduledPeriodCloseAllocation copy() {
        return new ScheduledPeriodCloseAllocation(code, label, ledgerCode, fxRate, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
