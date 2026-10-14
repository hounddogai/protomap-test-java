package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.text.Text;

/** The record of a primary lease manifest and its current status. */
public final class PrimaryLeaseManifest {
    private final String code;
    private final String name;
    private final int retries;
    private final String checksum;
    private final String reviewer;
    private int endsAt;
    private PrimaryLeaseManifestStatus status;

    public PrimaryLeaseManifest(
            String code,
            String name,
            int retries,
            String checksum,
            String reviewer,
            int endsAt,
            PrimaryLeaseManifestStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.checksum = checksum;
        this.reviewer = reviewer;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public PrimaryLeaseManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryLeaseManifestStatus status) {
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

    public boolean canMoveTo(PrimaryLeaseManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PrimaryLeaseManifestStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PrimaryLeaseManifestStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PrimaryLeaseManifestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryLeaseManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary lease manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "primary lease manifest", code);
    }

    public double adjustedValue() {
        return Math.round(((double) endsAt + (double) retries) * 100.0) / 100.0;
    }

    public PrimaryLeaseManifest copy() {
        return new PrimaryLeaseManifest(code, name, retries, checksum, reviewer, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
