package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.text.Text;

/** One performance obligation checkpoint, with what the planners need to act on it. */
public final class PerformanceObligationCheckpoint {
    private final String code;
    private final String title;
    private int createdAt;
    private final String label;
    private final double taxRate;
    private final String source;
    private final int priority;
    private final double floorValue;
    private final String locale;
    private final int tenorDays;
    private final boolean visible;
    private PerformanceObligationCheckpointStatus status;

    public PerformanceObligationCheckpoint(
            String code,
            String title,
            int createdAt,
            String label,
            double taxRate,
            String source,
            int priority,
            double floorValue,
            String locale,
            int tenorDays,
            boolean visible,
            PerformanceObligationCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.label = label;
        this.taxRate = taxRate;
        this.source = source;
        this.priority = priority;
        this.floorValue = floorValue;
        this.locale = locale;
        this.tenorDays = tenorDays;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSource() {
        return source;
    }

    public int getPriority() {
        return priority;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getLocale() {
        return locale;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isVisible() {
        return visible;
    }

    public PerformanceObligationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationCheckpointStatus status) {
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

    public boolean canMoveTo(PerformanceObligationCheckpointStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PerformanceObligationCheckpointStatus.READY || next == PerformanceObligationCheckpointStatus.DRAINING;
            }
            case READY -> {
                return next == PerformanceObligationCheckpointStatus.DRAINING;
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

    public void moveTo(PerformanceObligationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "performance obligation checkpoint", code);
    }

    public double netTotal() {
        return Math.round(((double) createdAt + (double) priority) * 100.0) / 100.0;
    }

    public PerformanceObligationCheckpoint copy() {
        return new PerformanceObligationCheckpoint(
                code,
                title,
                createdAt,
                label,
                taxRate,
                source,
                priority,
                floorValue,
                locale,
                tenorDays,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
