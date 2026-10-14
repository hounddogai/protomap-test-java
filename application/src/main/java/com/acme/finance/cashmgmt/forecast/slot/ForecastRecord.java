package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.text.Text;

/** One forecast record, with what the planners need to act on it. */
public final class ForecastRecord {
    private String code;
    private String title;
    private double weight;
    private final String segment;
    private final int tenorDays;
    private ForecastRecordStatus status;

    public ForecastRecord(
            String code,
            String title,
            double weight,
            String segment,
            int tenorDays,
            ForecastRecordStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.segment = segment;
        this.tenorDays = tenorDays;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getSegment() {
        return segment;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public ForecastRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastRecordStatus status) {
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

    public boolean canMoveTo(ForecastRecordStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ForecastRecordStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ForecastRecordStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ForecastRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "forecast record", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) tenorDays + weight) * 100.0) / 100.0;
    }

    public ForecastRecord copy() {
        return new ForecastRecord(code, title, weight, segment, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
