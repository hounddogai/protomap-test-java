package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.kit.text.Text;

/** One scenario forecast, with what the planners need to act on it. */
public final class ScenarioForecast {
    private String code;
    private String label;
    private int graceDays;
    private final int tenorDays;
    private final String timezone;
    private final int sequence;
    private final boolean approved;
    private String currency;
    private final String name;
    private final String reviewer;
    private ScenarioForecastStatus status;

    public ScenarioForecast(
            String code,
            String label,
            int graceDays,
            int tenorDays,
            String timezone,
            int sequence,
            boolean approved,
            String currency,
            String name,
            String reviewer,
            ScenarioForecastStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.tenorDays = tenorDays;
        this.timezone = timezone;
        this.sequence = sequence;
        this.approved = approved;
        this.currency = currency;
        this.name = name;
        this.reviewer = reviewer;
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

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public ScenarioForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioForecastStatus status) {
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

    public boolean canMoveTo(ScenarioForecastStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScenarioForecastStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ScenarioForecastStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scenario forecast", code);
    }

    public double weightedTotal() {
        return Math.round((double) sequence * (double) graceDays * 100.0) / 100.0;
    }

    public ScenarioForecast copy() {
        return new ScenarioForecast(
                code,
                label,
                graceDays,
                tenorDays,
                timezone,
                sequence,
                approved,
                currency,
                name,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
