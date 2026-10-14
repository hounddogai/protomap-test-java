package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.kit.text.Text;

/** A manual pool assignment as the pool team keeps it. */
public final class ManualPoolAssignment {
    private final String code;
    private final String name;
    private final int limit;
    private final double threshold;
    private final String entityCode;
    private final int sequence;
    private int expiresAt;
    private final String unit;
    private ManualPoolAssignmentStatus status;

    public ManualPoolAssignment(
            String code,
            String name,
            int limit,
            double threshold,
            String entityCode,
            int sequence,
            int expiresAt,
            String unit,
            ManualPoolAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.threshold = threshold;
        this.entityCode = entityCode;
        this.sequence = sequence;
        this.expiresAt = expiresAt;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getSequence() {
        return sequence;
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

    public ManualPoolAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPoolAssignmentStatus status) {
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

    public boolean canMoveTo(ManualPoolAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ManualPoolAssignmentStatus.SUSPENDED || next == ManualPoolAssignmentStatus.CLOSED;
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

    public void moveTo(ManualPoolAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual pool assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "manual pool assignment", code);
    }

    public double weightedVolume() {
        return Math.round(((double) expiresAt - (double) limit) * 100.0) / 100.0;
    }

    public ManualPoolAssignment copy() {
        return new ManualPoolAssignment(code, name, limit, threshold, entityCode, sequence, expiresAt, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
