package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.text.Text;

/** A approval chain slot as the approval chain team keeps it. */
public final class ApprovalChainSlot {
    private final String code;
    private final String name;
    private final int retries;
    private final boolean pinned;
    private final int quantity;
    private final String source;
    private ApprovalChainSlotStatus status;

    public ApprovalChainSlot(
            String code,
            String name,
            int retries,
            boolean pinned,
            int quantity,
            String source,
            ApprovalChainSlotStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.pinned = pinned;
        this.quantity = quantity;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public ApprovalChainSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainSlotStatus status) {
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

    public boolean canMoveTo(ApprovalChainSlotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ApprovalChainSlotStatus.RUNNING || next == ApprovalChainSlotStatus.FAILED;
            }
            case RUNNING -> {
                return next == ApprovalChainSlotStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "approval chain slot", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) quantity - (double) retries) * 100.0) / 100.0;
    }

    public ApprovalChainSlot copy() {
        return new ApprovalChainSlot(code, name, retries, pinned, quantity, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
