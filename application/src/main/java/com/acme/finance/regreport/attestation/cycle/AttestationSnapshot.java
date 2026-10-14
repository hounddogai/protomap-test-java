package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.text.Text;

/** A attestation snapshot. Its code is unique within a tenant. */
public final class AttestationSnapshot {
    private final String code;
    private final String name;
    private final String contactEmail;
    private final double margin;
    private final double exposure;
    private final int durationMinutes;
    private final String segment;
    private AttestationSnapshotStatus status;

    public AttestationSnapshot(
            String code,
            String name,
            String contactEmail,
            double margin,
            double exposure,
            int durationMinutes,
            String segment,
            AttestationSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.margin = margin;
        this.exposure = exposure;
        this.durationMinutes = durationMinutes;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getMargin() {
        return margin;
    }

    public double getExposure() {
        return exposure;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSegment() {
        return segment;
    }

    public AttestationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationSnapshotStatus status) {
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

    public boolean canMoveTo(AttestationSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AttestationSnapshotStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == AttestationSnapshotStatus.SUSPENDED || next == AttestationSnapshotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == AttestationSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AttestationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "attestation snapshot", code);
    }

    public double netExposure() {
        return Math.round((double) durationMinutes * exposure * 100.0) / 100.0;
    }

    public AttestationSnapshot copy() {
        return new AttestationSnapshot(code, name, contactEmail, margin, exposure, durationMinutes, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
