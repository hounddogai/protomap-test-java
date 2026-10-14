package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.text.Text;

/** One lease window, with what the planners need to act on it. */
public final class LeaseWindow {
    private final String code;
    private String name;
    private String currency;
    private int priority;
    private double exposure;
    private LeaseWindowStatus status;

    public LeaseWindow(
            String code,
            String name,
            String currency,
            int priority,
            double exposure,
            LeaseWindowStatus status) {
        this.code = code;
        this.name = name;
        this.currency = currency;
        this.priority = priority;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public LeaseWindowStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseWindowStatus status) {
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

    public boolean canMoveTo(LeaseWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LeaseWindowStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == LeaseWindowStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LeaseWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round((exposure + (double) priority) * 100.0) / 100.0;
    }

    public LeaseWindow copy() {
        return new LeaseWindow(code, name, currency, priority, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
