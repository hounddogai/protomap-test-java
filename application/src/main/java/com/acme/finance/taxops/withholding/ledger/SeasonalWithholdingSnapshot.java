package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.text.Text;

/** One seasonal withholding snapshot, with what the planners need to act on it. */
public final class SeasonalWithholdingSnapshot {
    private final String code;
    private String title;
    private final int priority;
    private double interestRate;
    private final double margin;
    private int version;
    private final int capacity;
    private final String phone;
    private SeasonalWithholdingSnapshotStatus status;

    public SeasonalWithholdingSnapshot(
            String code,
            String title,
            int priority,
            double interestRate,
            double margin,
            int version,
            int capacity,
            String phone,
            SeasonalWithholdingSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.interestRate = interestRate;
        this.margin = margin;
        this.version = version;
        this.capacity = capacity;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPriority() {
        return priority;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getMargin() {
        return margin;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getPhone() {
        return phone;
    }

    public SeasonalWithholdingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalWithholdingSnapshotStatus status) {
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

    public boolean canMoveTo(SeasonalWithholdingSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SeasonalWithholdingSnapshotStatus.DRAINING;
            }
            case WARMING -> {
                return next == SeasonalWithholdingSnapshotStatus.DRAINING;
            }
            case READY -> {
                return next == SeasonalWithholdingSnapshotStatus.DRAINING || next == SeasonalWithholdingSnapshotStatus.STOPPED;
            }
            case DRAINING -> {
                return next == SeasonalWithholdingSnapshotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalWithholdingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal withholding snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) version - (double) capacity) * 100.0) / 100.0;
    }

    public SeasonalWithholdingSnapshot copy() {
        return new SeasonalWithholdingSnapshot(
                code,
                title,
                priority,
                interestRate,
                margin,
                version,
                capacity,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
