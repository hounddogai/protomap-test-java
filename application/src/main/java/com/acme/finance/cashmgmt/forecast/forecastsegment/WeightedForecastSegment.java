package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;

/** A weighted forecast segment. Its code is unique within a tenant. */
public final class WeightedForecastSegment {
    private String code;
    private String label;
    private double ceiling;
    private final int sequence;
    private final boolean archived;
    private final boolean pinned;
    private WeightedForecastSegmentStatus status;

    public WeightedForecastSegment(
            String code,
            String label,
            double ceiling,
            int sequence,
            boolean archived,
            boolean pinned,
            WeightedForecastSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.sequence = sequence;
        this.archived = archived;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isPinned() {
        return pinned;
    }

    public WeightedForecastSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedForecastSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedForecastSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedForecastSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted forecast segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round((ceiling - (double) sequence) * 100.0) / 100.0;
    }

    public WeightedForecastSegment copy() {
        return new WeightedForecastSegment(code, label, ceiling, sequence, archived, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
