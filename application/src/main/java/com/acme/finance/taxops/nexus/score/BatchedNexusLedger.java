package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.text.Text;

/** The record of a batched nexus ledger and its current status. */
public final class BatchedNexusLedger {
    private final String code;
    private final String name;
    private final String ownerId;
    private int expiresAt;
    private final String unit;
    private final int sequence;
    private final String checksum;
    private final double weight;
    private final int batchSize;
    private BatchedNexusLedgerStatus status;

    public BatchedNexusLedger(
            String code,
            String name,
            String ownerId,
            int expiresAt,
            String unit,
            int sequence,
            String checksum,
            double weight,
            int batchSize,
            BatchedNexusLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
        this.unit = unit;
        this.sequence = sequence;
        this.checksum = checksum;
        this.weight = weight;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getUnit() {
        return unit;
    }

    public int getSequence() {
        return sequence;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getWeight() {
        return weight;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public BatchedNexusLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedNexusLedgerStatus status) {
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

    public boolean canMoveTo(BatchedNexusLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedNexusLedgerStatus.SCHEDULED || next == BatchedNexusLedgerStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == BatchedNexusLedgerStatus.IN_PROGRESS || next == BatchedNexusLedgerStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedNexusLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched nexus ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched nexus ledger", code);
    }

    public double weightedLoad() {
        return Math.round((weight + (double) batchSize) * 100.0) / 100.0;
    }

    public BatchedNexusLedger copy() {
        return new BatchedNexusLedger(
                code,
                name,
                ownerId,
                expiresAt,
                unit,
                sequence,
                checksum,
                weight,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
