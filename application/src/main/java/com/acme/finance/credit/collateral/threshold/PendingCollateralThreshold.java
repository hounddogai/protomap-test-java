package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.text.Text;

/** A pending collateral threshold as the collateral team keeps it. */
public final class PendingCollateralThreshold {
    private final String code;
    private final String label;
    private final int attempts;
    private final double exposure;
    private final String region;
    private final int capacity;
    private final int limit;
    private PendingCollateralThresholdStatus status;

    public PendingCollateralThreshold(
            String code,
            String label,
            int attempts,
            double exposure,
            String region,
            int capacity,
            int limit,
            PendingCollateralThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.exposure = exposure;
        this.region = region;
        this.capacity = capacity;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getExposure() {
        return exposure;
    }

    public String getRegion() {
        return region;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getLimit() {
        return limit;
    }

    public PendingCollateralThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCollateralThresholdStatus status) {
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

    public boolean canMoveTo(PendingCollateralThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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
                return next == PendingCollateralThresholdStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PendingCollateralThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending collateral threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveTotal() {
        return Math.round(((double) attempts + (double) limit) * 100.0) / 100.0;
    }

    public PendingCollateralThreshold copy() {
        return new PendingCollateralThreshold(code, label, attempts, exposure, region, capacity, limit, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
