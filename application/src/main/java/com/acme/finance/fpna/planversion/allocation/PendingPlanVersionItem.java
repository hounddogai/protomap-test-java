package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.text.Text;

/** A pending plan version item as the plan version team keeps it. */
public final class PendingPlanVersionItem {
    private String code;
    private final String title;
    private int createdAt;
    private final int priority;
    private int updatedAt;
    private final boolean archived;
    private String ledgerCode;
    private final boolean visible;
    private final int valueDate;
    private PendingPlanVersionItemStatus status;

    public PendingPlanVersionItem(
            String code,
            String title,
            int createdAt,
            int priority,
            int updatedAt,
            boolean archived,
            String ledgerCode,
            boolean visible,
            int valueDate,
            PendingPlanVersionItemStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.priority = priority;
        this.updatedAt = updatedAt;
        this.archived = archived;
        this.ledgerCode = ledgerCode;
        this.visible = visible;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getPriority() {
        return priority;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PendingPlanVersionItemStatus getStatus() {
        return status;
    }

    public void setStatus(PendingPlanVersionItemStatus status) {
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

    public boolean canMoveTo(PendingPlanVersionItemStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PendingPlanVersionItemStatus.DRAINING || next == PendingPlanVersionItemStatus.STOPPED;
            }
            case READY -> {
                return next == PendingPlanVersionItemStatus.DRAINING;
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

    public void moveTo(PendingPlanVersionItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending plan version item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending plan version item", code);
    }

    public double netValue() {
        return Math.round(((double) updatedAt - (double) valueDate) * 100.0) / 100.0;
    }

    public PendingPlanVersionItem copy() {
        return new PendingPlanVersionItem(
                code,
                title,
                createdAt,
                priority,
                updatedAt,
                archived,
                ledgerCode,
                visible,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
