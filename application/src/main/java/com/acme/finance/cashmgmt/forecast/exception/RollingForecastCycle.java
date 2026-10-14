package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.text.Text;

/** A rolling forecast cycle as the forecast team keeps it. */
public final class RollingForecastCycle {
    private String code;
    private String title;
    private final boolean visible;
    private final int retries;
    private final boolean approved;
    private RollingForecastCycleStatus status;

    public RollingForecastCycle(
            String code,
            String title,
            boolean visible,
            int retries,
            boolean approved,
            RollingForecastCycleStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.retries = retries;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isApproved() {
        return approved;
    }

    public RollingForecastCycleStatus getStatus() {
        return status;
    }

    public void setStatus(RollingForecastCycleStatus status) {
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

    public boolean canMoveTo(RollingForecastCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingForecastCycleStatus.PENDING;
            }
            case PENDING -> {
                return next == RollingForecastCycleStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == RollingForecastCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RollingForecastCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling forecast cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling forecast cycle", code);
    }

    public double measuredValue() {
        return (double) retries;
    }

    public RollingForecastCycle copy() {
        return new RollingForecastCycle(code, title, visible, retries, approved, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
