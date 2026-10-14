package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.text.Text;

/** A attestation entry as the attestation team keeps it. */
public final class AttestationEntry {
    private final String code;
    private final String title;
    private final String unit;
    private final int attempts;
    private final String checksum;
    private final String reviewer;
    private AttestationEntryStatus status;

    public AttestationEntry(
            String code,
            String title,
            String unit,
            int attempts,
            String checksum,
            String reviewer,
            AttestationEntryStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.attempts = attempts;
        this.checksum = checksum;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public AttestationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationEntryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AttestationEntryStatus.REJECTED || next == AttestationEntryStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == AttestationEntryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AttestationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public AttestationEntry copy() {
        return new AttestationEntry(code, title, unit, attempts, checksum, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
