package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.text.Text;

/** A sweep checkpoint. Its code is unique within a tenant. */
public final class SweepCheckpoint {
    private final String code;
    private String title;
    private final boolean visible;
    private final boolean active;
    private int windowDays;
    private double minimum;
    private final double principal;
    private final double budget;
    private final double ceiling;
    private SweepCheckpointStatus status;

    public SweepCheckpoint(
            String code,
            String title,
            boolean visible,
            boolean active,
            int windowDays,
            double minimum,
            double principal,
            double budget,
            double ceiling,
            SweepCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.active = active;
        this.windowDays = windowDays;
        this.minimum = minimum;
        this.principal = principal;
        this.budget = budget;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public boolean isActive() {
        return active;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getBudget() {
        return budget;
    }

    public double getCeiling() {
        return ceiling;
    }

    public SweepCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(SweepCheckpointStatus status) {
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

    public boolean canMoveTo(SweepCheckpointStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SweepCheckpointStatus.READY;
            }
            case WARMING -> {
                return next == SweepCheckpointStatus.READY || next == SweepCheckpointStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == SweepCheckpointStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SweepCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round(budget * ceiling * 100.0) / 100.0;
    }

    public SweepCheckpoint copy() {
        return new SweepCheckpoint(
                code,
                title,
                visible,
                active,
                windowDays,
                minimum,
                principal,
                budget,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
