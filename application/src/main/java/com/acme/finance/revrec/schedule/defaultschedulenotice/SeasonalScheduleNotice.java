package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.text.Text;

/** One seasonal schedule notice, with what the planners need to act on it. */
public final class SeasonalScheduleNotice {
    private String code;
    private String label;
    private final double rate;
    private String category;
    private final int limit;
    private final boolean active;
    private final String unit;
    private final int windowDays;
    private final double score;
    private final String entityCode;
    private SeasonalScheduleNoticeStatus status;

    public SeasonalScheduleNotice(
            String code,
            String label,
            double rate,
            String category,
            int limit,
            boolean active,
            String unit,
            int windowDays,
            double score,
            String entityCode,
            SeasonalScheduleNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.category = category;
        this.limit = limit;
        this.active = active;
        this.unit = unit;
        this.windowDays = windowDays;
        this.score = score;
        this.entityCode = entityCode;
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

    public double getRate() {
        return rate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isActive() {
        return active;
    }

    public String getUnit() {
        return unit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getScore() {
        return score;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public SeasonalScheduleNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalScheduleNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalScheduleNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == SeasonalScheduleNoticeStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalScheduleNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal schedule notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedValue() {
        return Math.round((double) limit * rate * 100.0) / 100.0;
    }

    public SeasonalScheduleNotice copy() {
        return new SeasonalScheduleNotice(
                code,
                label,
                rate,
                category,
                limit,
                active,
                unit,
                windowDays,
                score,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
