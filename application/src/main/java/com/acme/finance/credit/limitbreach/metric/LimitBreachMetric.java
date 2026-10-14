package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.text.Text;

/** A limit breach metric as the limit breach team keeps it. */
public final class LimitBreachMetric {
    private final String code;
    private final String name;
    private final boolean archived;
    private final String source;
    private final String timezone;
    private int startsAt;
    private final double score;
    private LimitBreachMetricStatus status;

    public LimitBreachMetric(
            String code,
            String name,
            boolean archived,
            String source,
            String timezone,
            int startsAt,
            double score,
            LimitBreachMetricStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.source = source;
        this.timezone = timezone;
        this.startsAt = startsAt;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSource() {
        return source;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getScore() {
        return score;
    }

    public LimitBreachMetricStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachMetricStatus status) {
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

    public boolean canMoveTo(LimitBreachMetricStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LimitBreachMetricStatus.IN_REVIEW || next == LimitBreachMetricStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == LimitBreachMetricStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == LimitBreachMetricStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == LimitBreachMetricStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedValue() {
        return Math.round((score + (double) startsAt) * 100.0) / 100.0;
    }

    public LimitBreachMetric copy() {
        return new LimitBreachMetric(code, name, archived, source, timezone, startsAt, score, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
