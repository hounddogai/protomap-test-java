package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.text.Text;

/** One batched collateral segment, with what the planners need to act on it. */
public final class BatchedCollateralSegment {
    private final String code;
    private String name;
    private int expiresAt;
    private final int priority;
    private int retries;
    private int batchSize;
    private final double maximum;
    private final double floorValue;
    private int revision;
    private String ledgerCode;
    private BatchedCollateralSegmentStatus status;

    public BatchedCollateralSegment(
            String code,
            String name,
            int expiresAt,
            int priority,
            int retries,
            int batchSize,
            double maximum,
            double floorValue,
            int revision,
            String ledgerCode,
            BatchedCollateralSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.priority = priority;
        this.retries = retries;
        this.batchSize = batchSize;
        this.maximum = maximum;
        this.floorValue = floorValue;
        this.revision = revision;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getPriority() {
        return priority;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public BatchedCollateralSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCollateralSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedCollateralSegmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == BatchedCollateralSegmentStatus.ACTIVE || next == BatchedCollateralSegmentStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedCollateralSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched collateral segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round(((double) priority - (double) retries) * 100.0) / 100.0;
    }

    public BatchedCollateralSegment copy() {
        return new BatchedCollateralSegment(
                code,
                name,
                expiresAt,
                priority,
                retries,
                batchSize,
                maximum,
                floorValue,
                revision,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
