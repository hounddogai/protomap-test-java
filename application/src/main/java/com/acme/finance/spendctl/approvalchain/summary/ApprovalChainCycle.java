package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;

/** A approval chain cycle as the approval chain team keeps it. */
public final class ApprovalChainCycle {
    private String code;
    private String label;
    private final boolean active;
    private String unit;
    private final double taxRate;
    private int startsAt;
    private final int quantity;
    private final int endsAt;
    private ApprovalChainCycleStatus status;

    public ApprovalChainCycle(
            String code,
            String label,
            boolean active,
            String unit,
            double taxRate,
            int startsAt,
            int quantity,
            int endsAt,
            ApprovalChainCycleStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.unit = unit;
        this.taxRate = taxRate;
        this.startsAt = startsAt;
        this.quantity = quantity;
        this.endsAt = endsAt;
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

    public boolean isActive() {
        return active;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public ApprovalChainCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainCycleStatus status) {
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

    public boolean canMoveTo(ApprovalChainCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ApprovalChainCycleStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ApprovalChainCycleStatus.SUSPENDED || next == ApprovalChainCycleStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == ApprovalChainCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "approval chain cycle", code);
    }

    public double netLoad() {
        return Math.round((double) endsAt * (double) quantity * 100.0) / 100.0;
    }

    public ApprovalChainCycle copy() {
        return new ApprovalChainCycle(code, label, active, unit, taxRate, startsAt, quantity, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
