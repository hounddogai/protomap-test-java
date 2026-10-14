package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a cash position window and its current status. */
public final class CashPositionWindow {
    private String code;
    private String name;
    private final int priority;
    private int tenorDays;
    private final int windowDays;
    private CashPositionWindowStatus status;

    public CashPositionWindow(
            String code,
            String name,
            int priority,
            int tenorDays,
            int windowDays,
            CashPositionWindowStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.tenorDays = tenorDays;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPriority() {
        return priority;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public CashPositionWindowStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionWindowStatus status) {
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

    public boolean canMoveTo(CashPositionWindowStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == CashPositionWindowStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == CashPositionWindowStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) tenorDays + (double) windowDays) * 100.0) / 100.0;
    }

    public CashPositionWindow copy() {
        return new CashPositionWindow(code, name, priority, tenorDays, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
