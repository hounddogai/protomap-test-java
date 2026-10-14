package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.text.Text;

/** A regional sweep segment. Its code is unique within a tenant. */
public final class RegionalSweepSegment {
    private final String code;
    private final String name;
    private final int capacity;
    private final int attempts;
    private final String label;
    private final double threshold;
    private final String summary;
    private final double taxRate;
    private RegionalSweepSegmentStatus status;

    public RegionalSweepSegment(
            String code,
            String name,
            int capacity,
            int attempts,
            String label,
            double threshold,
            String summary,
            double taxRate,
            RegionalSweepSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.attempts = attempts;
        this.label = label;
        this.threshold = threshold;
        this.summary = summary;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLabel() {
        return label;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getSummary() {
        return summary;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public RegionalSweepSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalSweepSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalSweepSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RegionalSweepSegmentStatus.IN_PROGRESS || next == RegionalSweepSegmentStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == RegionalSweepSegmentStatus.IN_PROGRESS || next == RegionalSweepSegmentStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalSweepSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional sweep segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "regional sweep segment", code);
    }

    public double weightedTotal() {
        return Math.round((taxRate - (double) attempts) * 100.0) / 100.0;
    }

    public RegionalSweepSegment copy() {
        return new RegionalSweepSegment(code, name, capacity, attempts, label, threshold, summary, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
