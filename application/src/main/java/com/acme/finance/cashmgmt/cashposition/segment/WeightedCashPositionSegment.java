package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;

/** A weighted cash position segment as the cash position team keeps it. */
public final class WeightedCashPositionSegment {
    private final String code;
    private final String name;
    private final String summary;
    private final double floorValue;
    private final int quantity;
    private int expiresAt;
    private WeightedCashPositionSegmentStatus status;

    public WeightedCashPositionSegment(
            String code,
            String name,
            String summary,
            double floorValue,
            int quantity,
            int expiresAt,
            WeightedCashPositionSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.floorValue = floorValue;
        this.quantity = quantity;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public WeightedCashPositionSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCashPositionSegmentStatus status) {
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

    public boolean canMoveTo(WeightedCashPositionSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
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
                return next == WeightedCashPositionSegmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == WeightedCashPositionSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WeightedCashPositionSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted cash position segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round((floorValue - (double) expiresAt) * 100.0) / 100.0;
    }

    public WeightedCashPositionSegment copy() {
        return new WeightedCashPositionSegment(code, name, summary, floorValue, quantity, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
