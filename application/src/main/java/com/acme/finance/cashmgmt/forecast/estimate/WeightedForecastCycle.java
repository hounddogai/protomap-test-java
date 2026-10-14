package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.text.Text;

/** One weighted forecast cycle, with what the planners need to act on it. */
public final class WeightedForecastCycle {
    private final String code;
    private final String label;
    private final String source;
    private final double principal;
    private final String unit;
    private final boolean archived;
    private final boolean active;
    private final boolean visible;
    private final String description;
    private int startsAt;
    private WeightedForecastCycleStatus status;

    public WeightedForecastCycle(
            String code,
            String label,
            String source,
            double principal,
            String unit,
            boolean archived,
            boolean active,
            boolean visible,
            String description,
            int startsAt,
            WeightedForecastCycleStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.principal = principal;
        this.unit = unit;
        this.archived = archived;
        this.active = active;
        this.visible = visible;
        this.description = description;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getDescription() {
        return description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public WeightedForecastCycleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedForecastCycleStatus status) {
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

    public boolean canMoveTo(WeightedForecastCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == WeightedForecastCycleStatus.ACTIVE || next == WeightedForecastCycleStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == WeightedForecastCycleStatus.SUSPENDED || next == WeightedForecastCycleStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == WeightedForecastCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedForecastCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted forecast cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted forecast cycle", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) startsAt + principal) * 100.0) / 100.0;
    }

    public WeightedForecastCycle copy() {
        return new WeightedForecastCycle(
                code,
                label,
                source,
                principal,
                unit,
                archived,
                active,
                visible,
                description,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
