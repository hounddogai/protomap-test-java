package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.text.Text;

/** The record of a tiered statutory return snapshot and its current status. */
public final class TieredStatutoryReturnSnapshot {
    private String code;
    private final String title;
    private int version;
    private final String notes;
    private final double taxRate;
    private int sequence;
    private int revision;
    private TieredStatutoryReturnSnapshotStatus status;

    public TieredStatutoryReturnSnapshot(
            String code,
            String title,
            int version,
            String notes,
            double taxRate,
            int sequence,
            int revision,
            TieredStatutoryReturnSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.notes = notes;
        this.taxRate = taxRate;
        this.sequence = sequence;
        this.revision = revision;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getNotes() {
        return notes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public TieredStatutoryReturnSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(TieredStatutoryReturnSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredStatutoryReturnSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TieredStatutoryReturnSnapshotStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == TieredStatutoryReturnSnapshotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredStatutoryReturnSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered statutory return snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) sequence - (double) version) * 100.0) / 100.0;
    }

    public TieredStatutoryReturnSnapshot copy() {
        return new TieredStatutoryReturnSnapshot(code, title, version, notes, taxRate, sequence, revision, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
