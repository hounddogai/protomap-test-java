package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.text.Text;

/** One seasonal limit breach segment, with what the planners need to act on it. */
public final class SeasonalLimitBreachSegment {
    private String code;
    private String label;
    private final String segment;
    private final int durationMinutes;
    private final double cost;
    private String summary;
    private int windowDays;
    private SeasonalLimitBreachSegmentStatus status;

    public SeasonalLimitBreachSegment(
            String code,
            String label,
            String segment,
            int durationMinutes,
            double cost,
            String summary,
            int windowDays,
            SeasonalLimitBreachSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.durationMinutes = durationMinutes;
        this.cost = cost;
        this.summary = summary;
        this.windowDays = windowDays;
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

    public String getSegment() {
        return segment;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getCost() {
        return cost;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public SeasonalLimitBreachSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalLimitBreachSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalLimitBreachSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == SeasonalLimitBreachSegmentStatus.PUBLISHED || next == SeasonalLimitBreachSegmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == SeasonalLimitBreachSegmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalLimitBreachSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal limit breach segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedVolume() {
        return Math.round((double) windowDays * cost * 100.0) / 100.0;
    }

    public SeasonalLimitBreachSegment copy() {
        return new SeasonalLimitBreachSegment(code, label, segment, durationMinutes, cost, summary, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
