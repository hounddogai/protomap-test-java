package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.text.Text;

/** One driver snapshot, with what the planners need to act on it. */
public final class DriverSnapshot {
    private final String code;
    private final String label;
    private final String segment;
    private final double taxRate;
    private final double rate;
    private final String glAccount;
    private final boolean archived;
    private final String summary;
    private final String unit;
    private DriverSnapshotStatus status;

    public DriverSnapshot(
            String code,
            String label,
            String segment,
            double taxRate,
            double rate,
            String glAccount,
            boolean archived,
            String summary,
            String unit,
            DriverSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.taxRate = taxRate;
        this.rate = rate;
        this.glAccount = glAccount;
        this.archived = archived;
        this.summary = summary;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getRate() {
        return rate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSummary() {
        return summary;
    }

    public String getUnit() {
        return unit;
    }

    public DriverSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(DriverSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                return next == DriverSnapshotStatus.RUNNING || next == DriverSnapshotStatus.FAILED;
            }
            case QUEUED -> {
                return next == DriverSnapshotStatus.DONE;
            }
            case RUNNING -> {
                return next == DriverSnapshotStatus.DONE || next == DriverSnapshotStatus.FAILED;
            }
            case DONE -> {
                return next == DriverSnapshotStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DriverSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedExposure() {
        return Math.round(taxRate * rate * 100.0) / 100.0;
    }

    public DriverSnapshot copy() {
        return new DriverSnapshot(code, label, segment, taxRate, rate, glAccount, archived, summary, unit, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
