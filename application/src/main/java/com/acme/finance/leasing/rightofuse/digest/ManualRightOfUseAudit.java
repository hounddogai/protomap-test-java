package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.text.Text;

/** One manual right of use audit, with what the planners need to act on it. */
public final class ManualRightOfUseAudit {
    private final String code;
    private String label;
    private final int capacity;
    private String notes;
    private int quantity;
    private ManualRightOfUseAuditStatus status;

    public ManualRightOfUseAudit(
            String code,
            String label,
            int capacity,
            String notes,
            int quantity,
            ManualRightOfUseAuditStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.notes = notes;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public ManualRightOfUseAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRightOfUseAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualRightOfUseAuditStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ManualRightOfUseAuditStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ManualRightOfUseAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual right of use audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedValue() {
        return Math.round((double) capacity * (double) quantity * 100.0) / 100.0;
    }

    public ManualRightOfUseAudit copy() {
        return new ManualRightOfUseAudit(code, label, capacity, notes, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
