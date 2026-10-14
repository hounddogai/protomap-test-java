package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.text.Text;

/** A lenient allocation estimate as the allocation team keeps it. */
public final class LenientAllocationEstimate {
    private final String code;
    private final String label;
    private int version;
    private final boolean archived;
    private final double maximum;
    private final double ceiling;
    private LenientAllocationEstimateStatus status;

    public LenientAllocationEstimate(
            String code,
            String label,
            int version,
            boolean archived,
            double maximum,
            double ceiling,
            LenientAllocationEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.archived = archived;
        this.maximum = maximum;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public LenientAllocationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(LenientAllocationEstimateStatus status) {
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

    public boolean canMoveTo(LenientAllocationEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LenientAllocationEstimateStatus.SCHEDULED || next == LenientAllocationEstimateStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LenientAllocationEstimateStatus.COMPLETED || next == LenientAllocationEstimateStatus.CANCELLED;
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

    public void moveTo(LenientAllocationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient allocation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveExposure() {
        return Math.round(ceiling * maximum * 100.0) / 100.0;
    }

    public LenientAllocationEstimate copy() {
        return new LenientAllocationEstimate(code, label, version, archived, maximum, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
