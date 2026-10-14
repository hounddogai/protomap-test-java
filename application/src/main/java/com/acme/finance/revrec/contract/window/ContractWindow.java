package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.text.Text;

/** A contract window as the contract team keeps it. */
public final class ContractWindow {
    private final String code;
    private final String label;
    private final String title;
    private final String ownerId;
    private final int priority;
    private final double approvalLimit;
    private final String source;
    private final int sequence;
    private ContractWindowStatus status;

    public ContractWindow(
            String code,
            String label,
            String title,
            String ownerId,
            int priority,
            double approvalLimit,
            String source,
            int sequence,
            ContractWindowStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.ownerId = ownerId;
        this.priority = priority;
        this.approvalLimit = approvalLimit;
        this.source = source;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getPriority() {
        return priority;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getSource() {
        return source;
    }

    public int getSequence() {
        return sequence;
    }

    public ContractWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ContractWindowStatus status) {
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

    public boolean canMoveTo(ContractWindowStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ContractWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(approvalLimit * (double) priority * 100.0) / 100.0;
    }

    public ContractWindow copy() {
        return new ContractWindow(code, label, title, ownerId, priority, approvalLimit, source, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
