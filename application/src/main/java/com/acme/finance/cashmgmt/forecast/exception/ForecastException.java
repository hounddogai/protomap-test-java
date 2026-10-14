package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.text.Text;

/** One forecast exception, with what the planners need to act on it. */
public final class ForecastException {
    private String code;
    private final String label;
    private final double ceiling;
    private final double budget;
    private final int windowDays;
    private String source;
    private final int limit;
    private ForecastExceptionStatus status;

    public ForecastException(
            String code,
            String label,
            double ceiling,
            double budget,
            int windowDays,
            String source,
            int limit,
            ForecastExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.budget = budget;
        this.windowDays = windowDays;
        this.source = source;
        this.limit = limit;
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

    public double getCeiling() {
        return ceiling;
    }

    public double getBudget() {
        return budget;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getLimit() {
        return limit;
    }

    public ForecastExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastExceptionStatus status) {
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

    public boolean canMoveTo(ForecastExceptionStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ForecastExceptionStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ForecastExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "forecast exception", code);
    }

    public double weightedVolume() {
        return Math.round(((double) windowDays + ceiling) * 100.0) / 100.0;
    }

    public ForecastException copy() {
        return new ForecastException(code, label, ceiling, budget, windowDays, source, limit, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
