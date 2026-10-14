package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;

/** A batched headcount plan manifest. Its code is unique within a tenant. */
public final class BatchedHeadcountPlanManifest {
    private String code;
    private final String label;
    private final int retries;
    private final double cost;
    private int expiresAt;
    private final int sequence;
    private final int attempts;
    private BatchedHeadcountPlanManifestStatus status;

    public BatchedHeadcountPlanManifest(
            String code,
            String label,
            int retries,
            double cost,
            int expiresAt,
            int sequence,
            int attempts,
            BatchedHeadcountPlanManifestStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.cost = cost;
        this.expiresAt = expiresAt;
        this.sequence = sequence;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public double getCost() {
        return cost;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getSequence() {
        return sequence;
    }

    public int getAttempts() {
        return attempts;
    }

    public BatchedHeadcountPlanManifestStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedHeadcountPlanManifestStatus status) {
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

    public boolean canMoveTo(BatchedHeadcountPlanManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BatchedHeadcountPlanManifestStatus.ACTIVE;
            }
            case PENDING -> {
                return next == BatchedHeadcountPlanManifestStatus.ACTIVE || next == BatchedHeadcountPlanManifestStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == BatchedHeadcountPlanManifestStatus.SUSPENDED;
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

    public void moveTo(BatchedHeadcountPlanManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched headcount plan manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) sequence + (double) attempts) * 100.0) / 100.0;
    }

    public BatchedHeadcountPlanManifest copy() {
        return new BatchedHeadcountPlanManifest(code, label, retries, cost, expiresAt, sequence, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
