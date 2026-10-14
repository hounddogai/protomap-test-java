package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.text.Text;

/** A default performance obligation mapping as the performance obligation team keeps it. */
public final class DefaultPerformanceObligationMapping {
    private String code;
    private String label;
    private String notes;
    private String category;
    private final int windowDays;
    private int startsAt;
    private final String timezone;
    private DefaultPerformanceObligationMappingStatus status;

    public DefaultPerformanceObligationMapping(
            String code,
            String label,
            String notes,
            String category,
            int windowDays,
            int startsAt,
            String timezone,
            DefaultPerformanceObligationMappingStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.category = category;
        this.windowDays = windowDays;
        this.startsAt = startsAt;
        this.timezone = timezone;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public DefaultPerformanceObligationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultPerformanceObligationMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultPerformanceObligationMappingStatus next) {
        switch (status) {
            case NEW -> {
                return next == DefaultPerformanceObligationMappingStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DefaultPerformanceObligationMappingStatus.DONE || next == DefaultPerformanceObligationMappingStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultPerformanceObligationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default performance obligation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) windowDays + (double) startsAt) * 100.0) / 100.0;
    }

    public DefaultPerformanceObligationMapping copy() {
        return new DefaultPerformanceObligationMapping(
                code,
                label,
                notes,
                category,
                windowDays,
                startsAt,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
