package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.text.Text;

/** A limit breach slot. Its code is unique within a tenant. */
public final class LimitBreachSlot {
    private final String code;
    private final String name;
    private final boolean pinned;
    private final double exposure;
    private final boolean visible;
    private final int limit;
    private final double rate;
    private LimitBreachSlotStatus status;

    public LimitBreachSlot(
            String code,
            String name,
            boolean pinned,
            double exposure,
            boolean visible,
            int limit,
            double rate,
            LimitBreachSlotStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.exposure = exposure;
        this.visible = visible;
        this.limit = limit;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getLimit() {
        return limit;
    }

    public double getRate() {
        return rate;
    }

    public LimitBreachSlotStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachSlotStatus status) {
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

    public boolean canMoveTo(LimitBreachSlotStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LimitBreachSlotStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == LimitBreachSlotStatus.REOPENED || next == LimitBreachSlotStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == LimitBreachSlotStatus.ARCHIVED;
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

    public void moveTo(LimitBreachSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((rate - (double) limit) * 100.0) / 100.0;
    }

    public LimitBreachSlot copy() {
        return new LimitBreachSlot(code, name, pinned, exposure, visible, limit, rate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
