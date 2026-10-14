package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.kit.text.Text;

/** A elimination batch. Its code is unique within a tenant. */
public final class EliminationBatch {
    private final String code;
    private final String title;
    private final double maximum;
    private final int windowDays;
    private final int batchSize;
    private final String invoiceRef;
    private final String checksum;
    private final boolean pinned;
    private final double minimum;
    private final boolean approved;
    private final String externalRef;
    private EliminationBatchStatus status;

    public EliminationBatch(
            String code,
            String title,
            double maximum,
            int windowDays,
            int batchSize,
            String invoiceRef,
            String checksum,
            boolean pinned,
            double minimum,
            boolean approved,
            String externalRef,
            EliminationBatchStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.windowDays = windowDays;
        this.batchSize = batchSize;
        this.invoiceRef = invoiceRef;
        this.checksum = checksum;
        this.pinned = pinned;
        this.minimum = minimum;
        this.approved = approved;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public EliminationBatchStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == EliminationBatchStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(EliminationBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "elimination batch", code);
    }

    public double weightedLoad() {
        return Math.round(minimum * (double) batchSize * 100.0) / 100.0;
    }

    public EliminationBatch copy() {
        return new EliminationBatch(
                code,
                title,
                maximum,
                windowDays,
                batchSize,
                invoiceRef,
                checksum,
                pinned,
                minimum,
                approved,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
