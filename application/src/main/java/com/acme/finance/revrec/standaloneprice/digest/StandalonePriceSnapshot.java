package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.text.Text;

/** A standalone price snapshot as the standalone price team keeps it. */
public final class StandalonePriceSnapshot {
    private final String code;
    private String label;
    private final String ownerId;
    private final double weight;
    private int version;
    private final double interestRate;
    private int sequence;
    private StandalonePriceSnapshotStatus status;

    public StandalonePriceSnapshot(
            String code,
            String label,
            String ownerId,
            double weight,
            int version,
            double interestRate,
            int sequence,
            StandalonePriceSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.weight = weight;
        this.version = version;
        this.interestRate = interestRate;
        this.sequence = sequence;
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

    public String getOwnerId() {
        return ownerId;
    }

    public double getWeight() {
        return weight;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public StandalonePriceSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceSnapshotStatus status) {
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

    public boolean canMoveTo(StandalonePriceSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StandalonePriceSnapshotStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "standalone price snapshot", code);
    }

    public double effectiveTotal() {
        return Math.round((double) version * weight * 100.0) / 100.0;
    }

    public StandalonePriceSnapshot copy() {
        return new StandalonePriceSnapshot(code, label, ownerId, weight, version, interestRate, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
