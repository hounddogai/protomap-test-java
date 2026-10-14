package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.text.Text;

/** A scheduled forecast draft as the forecast team keeps it. */
public final class ScheduledForecastDraft {
    private final String code;
    private String name;
    private final boolean archived;
    private String fiscalPeriod;
    private double score;
    private final double floorValue;
    private int capacity;
    private String segment;
    private final double minimum;
    private ScheduledForecastDraftStatus status;

    public ScheduledForecastDraft(
            String code,
            String name,
            boolean archived,
            String fiscalPeriod,
            double score,
            double floorValue,
            int capacity,
            String segment,
            double minimum,
            ScheduledForecastDraftStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.fiscalPeriod = fiscalPeriod;
        this.score = score;
        this.floorValue = floorValue;
        this.capacity = capacity;
        this.segment = segment;
        this.minimum = minimum;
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

    public boolean isArchived() {
        return archived;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getMinimum() {
        return minimum;
    }

    public ScheduledForecastDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledForecastDraftStatus status) {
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

    public boolean canMoveTo(ScheduledForecastDraftStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduledForecastDraftStatus.STOPPED;
            }
            case READY -> {
                return next == ScheduledForecastDraftStatus.DRAINING || next == ScheduledForecastDraftStatus.STOPPED;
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

    public void moveTo(ScheduledForecastDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled forecast draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedExposure() {
        return Math.round(score * floorValue * 100.0) / 100.0;
    }

    public ScheduledForecastDraft copy() {
        return new ScheduledForecastDraft(
                code,
                name,
                archived,
                fiscalPeriod,
                score,
                floorValue,
                capacity,
                segment,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
