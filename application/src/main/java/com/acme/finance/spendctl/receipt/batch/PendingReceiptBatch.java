package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.text.Text;

/** A pending receipt batch as the receipt team keeps it. */
public final class PendingReceiptBatch {
    private String code;
    private final String name;
    private int updatedAt;
    private final int limit;
    private final double interestRate;
    private final boolean active;
    private PendingReceiptBatchStatus status;

    public PendingReceiptBatch(
            String code,
            String name,
            int updatedAt,
            int limit,
            double interestRate,
            boolean active,
            PendingReceiptBatchStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.limit = limit;
        this.interestRate = interestRate;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getLimit() {
        return limit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isActive() {
        return active;
    }

    public PendingReceiptBatchStatus getStatus() {
        return status;
    }

    public void setStatus(PendingReceiptBatchStatus status) {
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

    public boolean canMoveTo(PendingReceiptBatchStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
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
                return next == PendingReceiptBatchStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PendingReceiptBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending receipt batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending receipt batch", code);
    }

    public double effectiveTotal() {
        return Math.round((double) limit * (double) updatedAt * 100.0) / 100.0;
    }

    public PendingReceiptBatch copy() {
        return new PendingReceiptBatch(code, name, updatedAt, limit, interestRate, active, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
