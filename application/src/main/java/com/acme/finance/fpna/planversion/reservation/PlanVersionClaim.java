package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a plan version claim and its current status. */
public final class PlanVersionClaim {
    private final String code;
    private final String name;
    private final double threshold;
    private final int capacity;
    private final double floorValue;
    private PlanVersionClaimStatus status;

    public PlanVersionClaim(
            String code,
            String name,
            double threshold,
            int capacity,
            double floorValue,
            PlanVersionClaimStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.capacity = capacity;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public PlanVersionClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PlanVersionClaimStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PlanVersionClaimStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PlanVersionClaimStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) capacity + threshold) * 100.0) / 100.0;
    }

    public PlanVersionClaim copy() {
        return new PlanVersionClaim(code, name, threshold, capacity, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
