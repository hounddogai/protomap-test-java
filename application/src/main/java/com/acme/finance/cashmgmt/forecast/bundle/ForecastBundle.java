package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a forecast bundle and its current status. */
public final class ForecastBundle {
    private final String code;
    private final String label;
    private int version;
    private final String segment;
    private final String timezone;
    private final String category;
    private final boolean pinned;
    private ForecastBundleStatus status;

    public ForecastBundle(
            String code,
            String label,
            int version,
            String segment,
            String timezone,
            String category,
            boolean pinned,
            ForecastBundleStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.segment = segment;
        this.timezone = timezone;
        this.category = category;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSegment() {
        return segment;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCategory() {
        return category;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ForecastBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastBundleStatus status) {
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

    public boolean canMoveTo(ForecastBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ForecastBundleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == ForecastBundleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ForecastBundleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ForecastBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "forecast bundle", code);
    }

    public double measuredValue() {
        return (double) version;
    }

    public ForecastBundle copy() {
        return new ForecastBundle(code, label, version, segment, timezone, category, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
