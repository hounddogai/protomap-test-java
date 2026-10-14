package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.text.Text;

/** A batched attestation batch. Its code is unique within a tenant. */
public final class BatchedAttestationBatch {
    private final String code;
    private final String name;
    private final String timezone;
    private final int durationMinutes;
    private final double floorValue;
    private final int batchSize;
    private BatchedAttestationBatchStatus status;

    public BatchedAttestationBatch(
            String code,
            String name,
            String timezone,
            int durationMinutes,
            double floorValue,
            int batchSize,
            BatchedAttestationBatchStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.durationMinutes = durationMinutes;
        this.floorValue = floorValue;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public BatchedAttestationBatchStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAttestationBatchStatus status) {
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

    public boolean canMoveTo(BatchedAttestationBatchStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedAttestationBatchStatus.SCHEDULED || next == BatchedAttestationBatchStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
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

    public void moveTo(BatchedAttestationBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched attestation batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) batchSize - (double) durationMinutes) * 100.0) / 100.0;
    }

    public BatchedAttestationBatch copy() {
        return new BatchedAttestationBatch(code, name, timezone, durationMinutes, floorValue, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
