package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.text.Text;

/** A regional filing snapshot. Its code is unique within a tenant. */
public final class RegionalFilingSnapshot {
    private String code;
    private final String label;
    private final int valueDate;
    private final double fxRate;
    private int startsAt;
    private final int sequence;
    private final double cost;
    private final boolean approved;
    private final double minimum;
    private String contactEmail;
    private String ownerId;
    private RegionalFilingSnapshotStatus status;

    public RegionalFilingSnapshot(
            String code,
            String label,
            int valueDate,
            double fxRate,
            int startsAt,
            int sequence,
            double cost,
            boolean approved,
            double minimum,
            String contactEmail,
            String ownerId,
            RegionalFilingSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.fxRate = fxRate;
        this.startsAt = startsAt;
        this.sequence = sequence;
        this.cost = cost;
        this.approved = approved;
        this.minimum = minimum;
        this.contactEmail = contactEmail;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getSequence() {
        return sequence;
    }

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public RegionalFilingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalFilingSnapshotStatus status) {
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

    public boolean canMoveTo(RegionalFilingSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RegionalFilingSnapshotStatus.CLOSED;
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
                return next == RegionalFilingSnapshotStatus.SUSPENDED || next == RegionalFilingSnapshotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RegionalFilingSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RegionalFilingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional filing snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) sequence - cost) * 100.0) / 100.0;
    }

    public RegionalFilingSnapshot copy() {
        return new RegionalFilingSnapshot(
                code,
                label,
                valueDate,
                fxRate,
                startsAt,
                sequence,
                cost,
                approved,
                minimum,
                contactEmail,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
