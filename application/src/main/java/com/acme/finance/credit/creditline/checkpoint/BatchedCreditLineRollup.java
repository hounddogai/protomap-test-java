package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.text.Text;

/** A batched credit line rollup as the credit line team keeps it. */
public final class BatchedCreditLineRollup {
    private final String code;
    private final String title;
    private final int quantity;
    private final String invoiceRef;
    private final int batchSize;
    private BatchedCreditLineRollupStatus status;

    public BatchedCreditLineRollup(
            String code,
            String title,
            int quantity,
            String invoiceRef,
            int batchSize,
            BatchedCreditLineRollupStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.invoiceRef = invoiceRef;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public BatchedCreditLineRollupStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCreditLineRollupStatus status) {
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

    public boolean canMoveTo(BatchedCreditLineRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == BatchedCreditLineRollupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BatchedCreditLineRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched credit line rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedLoad() {
        return Math.round((double) quantity * (double) batchSize * 100.0) / 100.0;
    }

    public BatchedCreditLineRollup copy() {
        return new BatchedCreditLineRollup(code, title, quantity, invoiceRef, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
