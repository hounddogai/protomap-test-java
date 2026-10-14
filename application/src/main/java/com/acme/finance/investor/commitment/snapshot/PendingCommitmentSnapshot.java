package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.text.Text;

/** The record of a pending commitment snapshot and its current status. */
public final class PendingCommitmentSnapshot {
    private String code;
    private final String title;
    private int priority;
    private String fiscalPeriod;
    private String region;
    private final String checksum;
    private PendingCommitmentSnapshotStatus status;

    public PendingCommitmentSnapshot(
            String code,
            String title,
            int priority,
            String fiscalPeriod,
            String region,
            String checksum,
            PendingCommitmentSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.fiscalPeriod = fiscalPeriod;
        this.region = region;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getChecksum() {
        return checksum;
    }

    public PendingCommitmentSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCommitmentSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingCommitmentSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PendingCommitmentSnapshotStatus.REVOKED || next == PendingCommitmentSnapshotStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PendingCommitmentSnapshotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingCommitmentSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending commitment snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return (double) priority;
    }

    public PendingCommitmentSnapshot copy() {
        return new PendingCommitmentSnapshot(code, title, priority, fiscalPeriod, region, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
