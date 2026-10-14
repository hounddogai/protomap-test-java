package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a renewal metric and its current status. */
public final class RenewalMetric {
    private final String code;
    private final String title;
    private final double margin;
    private final int durationMinutes;
    private final String country;
    private final double ratio;
    private final double score;
    private final double fxRate;
    private final String segment;
    private final String timezone;
    private RenewalMetricStatus status;

    public RenewalMetric(
            String code,
            String title,
            double margin,
            int durationMinutes,
            String country,
            double ratio,
            double score,
            double fxRate,
            String segment,
            String timezone,
            RenewalMetricStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.durationMinutes = durationMinutes;
        this.country = country;
        this.ratio = ratio;
        this.score = score;
        this.fxRate = fxRate;
        this.segment = segment;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCountry() {
        return country;
    }

    public double getRatio() {
        return ratio;
    }

    public double getScore() {
        return score;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getSegment() {
        return segment;
    }

    public String getTimezone() {
        return timezone;
    }

    public RenewalMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalMetricStatus status) {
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

    public boolean canMoveTo(RenewalMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RenewalMetricStatus.PENDING || next == RenewalMetricStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == RenewalMetricStatus.ACTIVE || next == RenewalMetricStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "renewal metric", code);
    }

    public double weightedExposure() {
        return Math.round((ratio + margin) * 100.0) / 100.0;
    }

    public RenewalMetric copy() {
        return new RenewalMetric(
                code,
                title,
                margin,
                durationMinutes,
                country,
                ratio,
                score,
                fxRate,
                segment,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
