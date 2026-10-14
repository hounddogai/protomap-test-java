package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.text.Text;

/** The record of a capped allocation profile and its current status. */
public final class CappedAllocationProfile {
    private final String code;
    private final String label;
    private int startsAt;
    private final String description;
    private final double floorValue;
    private CappedAllocationProfileStatus status;

    public CappedAllocationProfile(
            String code,
            String label,
            int startsAt,
            String description,
            double floorValue,
            CappedAllocationProfileStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.description = description;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getDescription() {
        return description;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public CappedAllocationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAllocationProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedAllocationProfileStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedAllocationProfileStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == CappedAllocationProfileStatus.RESOLVED || next == CappedAllocationProfileStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedAllocationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped allocation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedVolume() {
        return Math.round((floorValue - (double) startsAt) * 100.0) / 100.0;
    }

    public CappedAllocationProfile copy() {
        return new CappedAllocationProfile(code, label, startsAt, description, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
