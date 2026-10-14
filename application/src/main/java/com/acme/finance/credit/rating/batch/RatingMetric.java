package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.text.Text;

/** The record of a rating metric and its current status. */
public final class RatingMetric {
    private final String code;
    private final String name;
    private int startsAt;
    private final int endsAt;
    private final double interestRate;
    private final String entityCode;
    private final double floorValue;
    private final int attempts;
    private final int quantity;
    private final boolean active;
    private final boolean approved;
    private RatingMetricStatus status;

    public RatingMetric(
            String code,
            String name,
            int startsAt,
            int endsAt,
            double interestRate,
            String entityCode,
            double floorValue,
            int attempts,
            int quantity,
            boolean active,
            boolean approved,
            RatingMetricStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.interestRate = interestRate;
        this.entityCode = entityCode;
        this.floorValue = floorValue;
        this.attempts = attempts;
        this.quantity = quantity;
        this.active = active;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isApproved() {
        return approved;
    }

    public RatingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RatingMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingMetricStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RatingMetricStatus.APPROVED;
            }
            case APPROVED -> {
                return next == RatingMetricStatus.REJECTED || next == RatingMetricStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) endsAt - (double) startsAt) * 100.0) / 100.0;
    }

    public RatingMetric copy() {
        return new RatingMetric(
                code,
                name,
                startsAt,
                endsAt,
                interestRate,
                entityCode,
                floorValue,
                attempts,
                quantity,
                active,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
