package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.text.Text;

/** A attestation group. Its code is unique within a tenant. */
public final class AttestationGroup {
    private final String code;
    private String name;
    private String title;
    private String label;
    private final int attempts;
    private final int batchSize;
    private AttestationGroupStatus status;

    public AttestationGroup(
            String code,
            String name,
            String title,
            String label,
            int attempts,
            int batchSize,
            AttestationGroupStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.label = label;
        this.attempts = attempts;
        this.batchSize = batchSize;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public AttestationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationGroupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AttestationGroupStatus.READY;
            }
            case WARMING -> {
                return next == AttestationGroupStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == AttestationGroupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AttestationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "attestation group", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) attempts - (double) batchSize) * 100.0) / 100.0;
    }

    public AttestationGroup copy() {
        return new AttestationGroup(code, name, title, label, attempts, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
