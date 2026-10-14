package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.text.Text;

/** A forecast target as the forecast team keeps it. */
public final class ForecastTarget {
    private final String code;
    private final String label;
    private final double margin;
    private final String channel;
    private final String summary;
    private final int valueDate;
    private final int windowDays;
    private final String costCenter;
    private ForecastTargetStatus status;

    public ForecastTarget(
            String code,
            String label,
            double margin,
            String channel,
            String summary,
            int valueDate,
            int windowDays,
            String costCenter,
            ForecastTargetStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.channel = channel;
        this.summary = summary;
        this.valueDate = valueDate;
        this.windowDays = windowDays;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMargin() {
        return margin;
    }

    public String getChannel() {
        return channel;
    }

    public String getSummary() {
        return summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public ForecastTargetStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastTargetStatus status) {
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

    public boolean canMoveTo(ForecastTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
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
                return next == ForecastTargetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ForecastTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((double) valueDate * (double) windowDays * 100.0) / 100.0;
    }

    public ForecastTarget copy() {
        return new ForecastTarget(code, label, margin, channel, summary, valueDate, windowDays, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
