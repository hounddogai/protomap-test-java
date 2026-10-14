package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.text.Text;

/** The record of a attestation checkpoint and its current status. */
public final class AttestationCheckpoint {
    private final String code;
    private String label;
    private String glAccount;
    private final String entityCode;
    private int priority;
    private final String checksum;
    private final String externalRef;
    private final int limit;
    private AttestationCheckpointStatus status;

    public AttestationCheckpoint(
            String code,
            String label,
            String glAccount,
            String entityCode,
            int priority,
            String checksum,
            String externalRef,
            int limit,
            AttestationCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.entityCode = entityCode;
        this.priority = priority;
        this.checksum = checksum;
        this.externalRef = externalRef;
        this.limit = limit;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getLimit() {
        return limit;
    }

    public AttestationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationCheckpointStatus status) {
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

    public boolean canMoveTo(AttestationCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AttestationCheckpointStatus.FAILED;
            }
            case RUNNING -> {
                return next == AttestationCheckpointStatus.DONE;
            }
            case DONE -> {
                return next == AttestationCheckpointStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AttestationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "attestation checkpoint", code);
    }

    public double projectedExposure() {
        return Math.round(((double) priority - (double) limit) * 100.0) / 100.0;
    }

    public AttestationCheckpoint copy() {
        return new AttestationCheckpoint(
                code,
                label,
                glAccount,
                entityCode,
                priority,
                checksum,
                externalRef,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
