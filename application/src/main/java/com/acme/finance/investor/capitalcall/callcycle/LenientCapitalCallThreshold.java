package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.text.Text;

/** One lenient capital call threshold, with what the planners need to act on it. */
public final class LenientCapitalCallThreshold {
    private final String code;
    private final String title;
    private final String unit;
    private final int quantity;
    private final double floorValue;
    private LenientCapitalCallThresholdStatus status;

    public LenientCapitalCallThreshold(
            String code,
            String title,
            String unit,
            int quantity,
            double floorValue,
            LenientCapitalCallThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.quantity = quantity;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public LenientCapitalCallThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCapitalCallThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientCapitalCallThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == LenientCapitalCallThresholdStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == LenientCapitalCallThresholdStatus.SUSPENDED || next == LenientCapitalCallThresholdStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientCapitalCallThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient capital call threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedTotal() {
        return Math.round((floorValue + (double) quantity) * 100.0) / 100.0;
    }

    public LenientCapitalCallThreshold copy() {
        return new LenientCapitalCallThreshold(code, title, unit, quantity, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
