package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.text.Text;

/** A tiered allocation override as the allocation team keeps it. */
public final class TieredAllocationOverride {
    private final String code;
    private final String title;
    private final boolean pinned;
    private final String segment;
    private final double floorValue;
    private final String reviewer;
    private final int tenorDays;
    private final double interestRate;
    private final boolean archived;
    private final String unit;
    private final String label;
    private TieredAllocationOverrideStatus status;

    public TieredAllocationOverride(
            String code,
            String title,
            boolean pinned,
            String segment,
            double floorValue,
            String reviewer,
            int tenorDays,
            double interestRate,
            boolean archived,
            String unit,
            String label,
            TieredAllocationOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.segment = segment;
        this.floorValue = floorValue;
        this.reviewer = reviewer;
        this.tenorDays = tenorDays;
        this.interestRate = interestRate;
        this.archived = archived;
        this.unit = unit;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSegment() {
        return segment;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getUnit() {
        return unit;
    }

    public String getLabel() {
        return label;
    }

    public TieredAllocationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(TieredAllocationOverrideStatus status) {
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

    public boolean canMoveTo(TieredAllocationOverrideStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredAllocationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered allocation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, title);
    }

    public double weightedExposure() {
        return Math.round((floorValue + interestRate) * 100.0) / 100.0;
    }

    public TieredAllocationOverride copy() {
        return new TieredAllocationOverride(
                code,
                title,
                pinned,
                segment,
                floorValue,
                reviewer,
                tenorDays,
                interestRate,
                archived,
                unit,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
