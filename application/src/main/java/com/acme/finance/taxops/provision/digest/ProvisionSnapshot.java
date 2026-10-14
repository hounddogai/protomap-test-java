package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.text.Text;

/** One provision snapshot, with what the planners need to act on it. */
public final class ProvisionSnapshot {
    private final String code;
    private final String label;
    private int expiresAt;
    private final int graceDays;
    private final int startsAt;
    private final int limit;
    private final int attempts;
    private final double exposure;
    private final double budget;
    private final String currency;
    private final double minimum;
    private ProvisionSnapshotStatus status;

    public ProvisionSnapshot(
            String code,
            String label,
            int expiresAt,
            int graceDays,
            int startsAt,
            int limit,
            int attempts,
            double exposure,
            double budget,
            String currency,
            double minimum,
            ProvisionSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.graceDays = graceDays;
        this.startsAt = startsAt;
        this.limit = limit;
        this.attempts = attempts;
        this.exposure = exposure;
        this.budget = budget;
        this.currency = currency;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getLimit() {
        return limit;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getExposure() {
        return exposure;
    }

    public double getBudget() {
        return budget;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMinimum() {
        return minimum;
    }

    public ProvisionSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionSnapshotStatus status) {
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

    public boolean canMoveTo(ProvisionSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ProvisionSnapshotStatus.READY || next == ProvisionSnapshotStatus.STOPPED;
            }
            case WARMING -> {
                return next == ProvisionSnapshotStatus.DRAINING;
            }
            case READY -> {
                return next == ProvisionSnapshotStatus.DRAINING || next == ProvisionSnapshotStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) expiresAt + budget) * 100.0) / 100.0;
    }

    public ProvisionSnapshot copy() {
        return new ProvisionSnapshot(
                code,
                label,
                expiresAt,
                graceDays,
                startsAt,
                limit,
                attempts,
                exposure,
                budget,
                currency,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
