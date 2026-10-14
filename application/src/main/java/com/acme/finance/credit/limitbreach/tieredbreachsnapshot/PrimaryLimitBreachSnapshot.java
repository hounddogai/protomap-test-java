package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.kit.text.Text;

/** A primary limit breach snapshot as the limit breach team keeps it. */
public final class PrimaryLimitBreachSnapshot {
    private final String code;
    private final String label;
    private final String source;
    private final int batchSize;
    private final String externalRef;
    private PrimaryLimitBreachSnapshotStatus status;

    public PrimaryLimitBreachSnapshot(
            String code,
            String label,
            String source,
            int batchSize,
            String externalRef,
            PrimaryLimitBreachSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.batchSize = batchSize;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PrimaryLimitBreachSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryLimitBreachSnapshotStatus status) {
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

    public boolean canMoveTo(PrimaryLimitBreachSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PrimaryLimitBreachSnapshotStatus.EXPIRED;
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

    public void moveTo(PrimaryLimitBreachSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary limit breach snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public PrimaryLimitBreachSnapshot copy() {
        return new PrimaryLimitBreachSnapshot(code, label, source, batchSize, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
