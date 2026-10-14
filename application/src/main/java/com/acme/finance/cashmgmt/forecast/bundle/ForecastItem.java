package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a forecast item and its current status. */
public final class ForecastItem {
    private final String code;
    private final String label;
    private final double principal;
    private final double margin;
    private final double fxRate;
    private int endsAt;
    private final String fiscalPeriod;
    private final int sequence;
    private final int startsAt;
    private ForecastItemStatus status;

    public ForecastItem(
            String code,
            String label,
            double principal,
            double margin,
            double fxRate,
            int endsAt,
            String fiscalPeriod,
            int sequence,
            int startsAt,
            ForecastItemStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.margin = margin;
        this.fxRate = fxRate;
        this.endsAt = endsAt;
        this.fiscalPeriod = fiscalPeriod;
        this.sequence = sequence;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMargin() {
        return margin;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getSequence() {
        return sequence;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public ForecastItemStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastItemStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ForecastItemStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ForecastItemStatus.VALIDATED || next == ForecastItemStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ForecastItemStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ForecastItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "forecast item", code);
    }

    public double projectedTotal() {
        return Math.round(((double) endsAt - margin) * 100.0) / 100.0;
    }

    public ForecastItem copy() {
        return new ForecastItem(
                code,
                label,
                principal,
                margin,
                fxRate,
                endsAt,
                fiscalPeriod,
                sequence,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
