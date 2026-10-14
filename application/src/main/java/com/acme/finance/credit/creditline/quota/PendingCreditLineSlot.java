package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;

/** The record of a pending credit line slot and its current status. */
public final class PendingCreditLineSlot {
    private final String code;
    private final String title;
    private final double ceiling;
    private final String description;
    private final int batchSize;
    private int updatedAt;
    private PendingCreditLineSlotStatus status;

    public PendingCreditLineSlot(
            String code,
            String title,
            double ceiling,
            String description,
            int batchSize,
            int updatedAt,
            PendingCreditLineSlotStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.description = description;
        this.batchSize = batchSize;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getDescription() {
        return description;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public PendingCreditLineSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCreditLineSlotStatus status) {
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

    public boolean canMoveTo(PendingCreditLineSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PendingCreditLineSlotStatus.COMPLETED || next == PendingCreditLineSlotStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingCreditLineSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending credit line slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending credit line slot", code);
    }

    public double adjustedTotal() {
        return Math.round(((double) updatedAt - (double) batchSize) * 100.0) / 100.0;
    }

    public PendingCreditLineSlot copy() {
        return new PendingCreditLineSlot(code, title, ceiling, description, batchSize, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
