package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.text.Text;

/** A provision cycle. Its code is unique within a tenant. */
public final class ProvisionCycle {
    private String code;
    private String label;
    private int createdAt;
    private final int quantity;
    private final double approvalLimit;
    private double margin;
    private ProvisionCycleStatus status;

    public ProvisionCycle(
            String code,
            String label,
            int createdAt,
            int quantity,
            double approvalLimit,
            double margin,
            ProvisionCycleStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.quantity = quantity;
        this.approvalLimit = approvalLimit;
        this.margin = margin;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public ProvisionCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionCycleStatus status) {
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

    public boolean canMoveTo(ProvisionCycleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ProvisionCycleStatus.READY || next == ProvisionCycleStatus.STOPPED;
            }
            case WARMING -> {
                return next == ProvisionCycleStatus.DRAINING || next == ProvisionCycleStatus.STOPPED;
            }
            case READY -> {
                return next == ProvisionCycleStatus.DRAINING || next == ProvisionCycleStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ProvisionCycleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netValue() {
        return Math.round(approvalLimit * (double) quantity * 100.0) / 100.0;
    }

    public ProvisionCycle copy() {
        return new ProvisionCycle(code, label, createdAt, quantity, approvalLimit, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
