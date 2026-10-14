package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a commitment allocation and its current status. */
public final class CommitmentAllocation {
    private final String code;
    private final String label;
    private final double taxRate;
    private final String counterparty;
    private final double floorValue;
    private final boolean visible;
    private CommitmentAllocationStatus status;

    public CommitmentAllocation(
            String code,
            String label,
            double taxRate,
            String counterparty,
            double floorValue,
            boolean visible,
            CommitmentAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.counterparty = counterparty;
        this.floorValue = floorValue;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isVisible() {
        return visible;
    }

    public CommitmentAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentAllocationStatus status) {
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

    public boolean canMoveTo(CommitmentAllocationStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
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
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CommitmentAllocationStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round((floorValue - taxRate) * 100.0) / 100.0;
    }

    public CommitmentAllocation copy() {
        return new CommitmentAllocation(code, label, taxRate, counterparty, floorValue, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
