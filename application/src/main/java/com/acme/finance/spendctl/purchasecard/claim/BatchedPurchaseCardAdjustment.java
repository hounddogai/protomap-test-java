package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;

/** One batched purchase card adjustment, with what the planners need to act on it. */
public final class BatchedPurchaseCardAdjustment {
    private final String code;
    private String label;
    private final int limit;
    private final double maximum;
    private String checksum;
    private BatchedPurchaseCardAdjustmentStatus status;

    public BatchedPurchaseCardAdjustment(
            String code,
            String label,
            int limit,
            double maximum,
            String checksum,
            BatchedPurchaseCardAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.maximum = maximum;
        this.checksum = checksum;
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

    public int getLimit() {
        return limit;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public BatchedPurchaseCardAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPurchaseCardAdjustmentStatus status) {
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

    public boolean canMoveTo(BatchedPurchaseCardAdjustmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == BatchedPurchaseCardAdjustmentStatus.RUNNING;
            }
            case QUEUED -> {
                return next == BatchedPurchaseCardAdjustmentStatus.RUNNING || next == BatchedPurchaseCardAdjustmentStatus.DONE;
            }
            case RUNNING -> {
                return next == BatchedPurchaseCardAdjustmentStatus.DONE;
            }
            case DONE -> {
                return next == BatchedPurchaseCardAdjustmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BatchedPurchaseCardAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched purchase card adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched purchase card adjustment", code);
    }

    public double effectiveTotal() {
        return Math.round((maximum + (double) limit) * 100.0) / 100.0;
    }

    public BatchedPurchaseCardAdjustment copy() {
        return new BatchedPurchaseCardAdjustment(code, label, limit, maximum, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
