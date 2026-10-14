package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a pending attestation checkpoint and its current status. */
public final class PendingAttestationCheckpoint {
    private final String code;
    private final String label;
    private final String unit;
    private final String segment;
    private final double minimum;
    private int createdAt;
    private PendingAttestationCheckpointStatus status;

    public PendingAttestationCheckpoint(
            String code,
            String label,
            String unit,
            String segment,
            double minimum,
            int createdAt,
            PendingAttestationCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.segment = segment;
        this.minimum = minimum;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public String getSegment() {
        return segment;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public PendingAttestationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAttestationCheckpointStatus status) {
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

    public boolean canMoveTo(PendingAttestationCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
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
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingAttestationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending attestation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveTotal() {
        return Math.round((minimum + (double) createdAt) * 100.0) / 100.0;
    }

    public PendingAttestationCheckpoint copy() {
        return new PendingAttestationCheckpoint(code, label, unit, segment, minimum, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
