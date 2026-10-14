package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.text.Text;

/** A lenient lease plan as the lease team keeps it. */
public final class LenientLeasePlan {
    private final String code;
    private final String name;
    private final String ownerId;
    private final double ceiling;
    private final double floorValue;
    private final String segment;
    private final String currency;
    private final double threshold;
    private final double ratio;
    private LenientLeasePlanStatus status;

    public LenientLeasePlan(
            String code,
            String name,
            String ownerId,
            double ceiling,
            double floorValue,
            String segment,
            String currency,
            double threshold,
            double ratio,
            LenientLeasePlanStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.ceiling = ceiling;
        this.floorValue = floorValue;
        this.segment = segment;
        this.currency = currency;
        this.threshold = threshold;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getSegment() {
        return segment;
    }

    public String getCurrency() {
        return currency;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getRatio() {
        return ratio;
    }

    public LenientLeasePlanStatus getStatus() {
        return status;
    }

    public void setStatus(LenientLeasePlanStatus status) {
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

    public boolean canMoveTo(LenientLeasePlanStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LenientLeasePlanStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LenientLeasePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient lease plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round((threshold - ceiling) * 100.0) / 100.0;
    }

    public LenientLeasePlan copy() {
        return new LenientLeasePlan(
                code,
                name,
                ownerId,
                ceiling,
                floorValue,
                segment,
                currency,
                threshold,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
