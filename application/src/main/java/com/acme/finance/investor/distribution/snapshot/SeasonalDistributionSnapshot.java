package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.text.Text;

/** A seasonal distribution snapshot. Its code is unique within a tenant. */
public final class SeasonalDistributionSnapshot {
    private final String code;
    private final String label;
    private final String summary;
    private final boolean active;
    private final int attempts;
    private SeasonalDistributionSnapshotStatus status;

    public SeasonalDistributionSnapshot(
            String code,
            String label,
            String summary,
            boolean active,
            int attempts,
            SeasonalDistributionSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.active = active;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isActive() {
        return active;
    }

    public int getAttempts() {
        return attempts;
    }

    public SeasonalDistributionSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalDistributionSnapshotStatus status) {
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

    public boolean canMoveTo(SeasonalDistributionSnapshotStatus next) {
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
                return next == SeasonalDistributionSnapshotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalDistributionSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal distribution snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public SeasonalDistributionSnapshot copy() {
        return new SeasonalDistributionSnapshot(code, label, summary, active, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
