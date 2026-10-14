package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.text.Text;

/** The record of a accrual slot and its current status. */
public final class AccrualSlot {
    private final String code;
    private final String name;
    private final double approvalLimit;
    private final int priority;
    private final String category;
    private final String source;
    private AccrualSlotStatus status;

    public AccrualSlot(
            String code,
            String name,
            double approvalLimit,
            int priority,
            String category,
            String source,
            AccrualSlotStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.priority = priority;
        this.category = category;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getPriority() {
        return priority;
    }

    public String getCategory() {
        return category;
    }

    public String getSource() {
        return source;
    }

    public AccrualSlotStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualSlotStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == AccrualSlotStatus.RESOLVED || next == AccrualSlotStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == AccrualSlotStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AccrualSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netExposure() {
        return Math.round(approvalLimit * (double) priority * 100.0) / 100.0;
    }

    public AccrualSlot copy() {
        return new AccrualSlot(code, name, approvalLimit, priority, category, source, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
