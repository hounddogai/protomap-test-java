package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.text.Text;

/** A exposure rollup as the exposure team keeps it. */
public final class ExposureRollup {
    private final String code;
    private String label;
    private final boolean visible;
    private final int windowDays;
    private final String timezone;
    private final int attempts;
    private int endsAt;
    private final double threshold;
    private final double cost;
    private final double principal;
    private ExposureRollupStatus status;

    public ExposureRollup(
            String code,
            String label,
            boolean visible,
            int windowDays,
            String timezone,
            int attempts,
            int endsAt,
            double threshold,
            double cost,
            double principal,
            ExposureRollupStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.windowDays = windowDays;
        this.timezone = timezone;
        this.attempts = attempts;
        this.endsAt = endsAt;
        this.threshold = threshold;
        this.cost = cost;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getCost() {
        return cost;
    }

    public double getPrincipal() {
        return principal;
    }

    public ExposureRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureRollupStatus status) {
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

    public boolean canMoveTo(ExposureRollupStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ExposureRollupStatus.SCHEDULED || next == ExposureRollupStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "exposure rollup", code);
    }

    public double weightedVolume() {
        return Math.round((threshold + (double) windowDays) * 100.0) / 100.0;
    }

    public ExposureRollup copy() {
        return new ExposureRollup(
                code,
                label,
                visible,
                windowDays,
                timezone,
                attempts,
                endsAt,
                threshold,
                cost,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
