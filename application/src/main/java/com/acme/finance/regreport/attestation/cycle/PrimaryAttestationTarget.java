package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A primary attestation target. Its code is unique within a tenant. */
public final class PrimaryAttestationTarget {
    private final String code;
    private final String label;
    private final String checksum;
    private final int priority;
    private int updatedAt;
    private final int sequence;
    private final int valueDate;
    private final int graceDays;
    private final List<String> tags;
    private final double fxRate;
    private PrimaryAttestationTargetStatus status;

    public PrimaryAttestationTarget(
            String code,
            String label,
            String checksum,
            int priority,
            int updatedAt,
            int sequence,
            int valueDate,
            int graceDays,
            List<String> tags,
            double fxRate,
            PrimaryAttestationTargetStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.priority = priority;
        this.updatedAt = updatedAt;
        this.sequence = sequence;
        this.valueDate = valueDate;
        this.graceDays = graceDays;
        this.tags = tags;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getPriority() {
        return priority;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getSequence() {
        return sequence;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFxRate() {
        return fxRate;
    }

    public PrimaryAttestationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAttestationTargetStatus status) {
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

    public boolean canMoveTo(PrimaryAttestationTargetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimaryAttestationTargetStatus.READY || next == PrimaryAttestationTargetStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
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
                return next == PrimaryAttestationTargetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryAttestationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary attestation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round((double) updatedAt * (double) priority * 100.0) / 100.0;
    }

    public PrimaryAttestationTarget copy() {
        return new PrimaryAttestationTarget(
                code,
                label,
                checksum,
                priority,
                updatedAt,
                sequence,
                valueDate,
                graceDays,
                tags,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
