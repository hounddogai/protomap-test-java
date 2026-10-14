package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.text.Text;

/** One default distribution override, with what the planners need to act on it. */
public final class DefaultDistributionOverride {
    private final String code;
    private final String label;
    private double maximum;
    private int startsAt;
    private final double interestRate;
    private final double score;
    private String segment;
    private final int durationMinutes;
    private final int windowDays;
    private final double budget;
    private DefaultDistributionOverrideStatus status;

    public DefaultDistributionOverride(
            String code,
            String label,
            double maximum,
            int startsAt,
            double interestRate,
            double score,
            String segment,
            int durationMinutes,
            int windowDays,
            double budget,
            DefaultDistributionOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.startsAt = startsAt;
        this.interestRate = interestRate;
        this.score = score;
        this.segment = segment;
        this.durationMinutes = durationMinutes;
        this.windowDays = windowDays;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getScore() {
        return score;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getBudget() {
        return budget;
    }

    public DefaultDistributionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultDistributionOverrideStatus status) {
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

    public boolean canMoveTo(DefaultDistributionOverrideStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == DefaultDistributionOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DefaultDistributionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default distribution override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netValue() {
        return Math.round(((double) windowDays + score) * 100.0) / 100.0;
    }

    public DefaultDistributionOverride copy() {
        return new DefaultDistributionOverride(
                code,
                label,
                maximum,
                startsAt,
                interestRate,
                score,
                segment,
                durationMinutes,
                windowDays,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
