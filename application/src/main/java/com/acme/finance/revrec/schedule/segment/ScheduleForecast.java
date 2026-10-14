package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.text.Text;

/** One schedule forecast, with what the planners need to act on it. */
public final class ScheduleForecast {
    private final String code;
    private final String label;
    private int revision;
    private final String locale;
    private final String region;
    private final double amount;
    private final double exposure;
    private final boolean pinned;
    private ScheduleForecastStatus status;

    public ScheduleForecast(
            String code,
            String label,
            int revision,
            String locale,
            String region,
            double amount,
            double exposure,
            boolean pinned,
            ScheduleForecastStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.locale = locale;
        this.region = region;
        this.amount = amount;
        this.exposure = exposure;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getLocale() {
        return locale;
    }

    public String getRegion() {
        return region;
    }

    public double getAmount() {
        return amount;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ScheduleForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleForecastStatus status) {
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

    public boolean canMoveTo(ScheduleForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ScheduleForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "schedule forecast", code);
    }

    public double effectiveValue() {
        return Math.round(amount * exposure * 100.0) / 100.0;
    }

    public ScheduleForecast copy() {
        return new ScheduleForecast(code, label, revision, locale, region, amount, exposure, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
