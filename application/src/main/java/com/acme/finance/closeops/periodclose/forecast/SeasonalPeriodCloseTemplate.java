package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal period close template and its current status. */
public final class SeasonalPeriodCloseTemplate {
    private final String code;
    private final String title;
    private final String currency;
    private final double interestRate;
    private String description;
    private final double floorValue;
    private int windowDays;
    private int version;
    private final double margin;
    private SeasonalPeriodCloseTemplateStatus status;

    public SeasonalPeriodCloseTemplate(
            String code,
            String title,
            String currency,
            double interestRate,
            String description,
            double floorValue,
            int windowDays,
            int version,
            double margin,
            SeasonalPeriodCloseTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.interestRate = interestRate;
        this.description = description;
        this.floorValue = floorValue;
        this.windowDays = windowDays;
        this.version = version;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMargin() {
        return margin;
    }

    public SeasonalPeriodCloseTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPeriodCloseTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalPeriodCloseTemplateStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == SeasonalPeriodCloseTemplateStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalPeriodCloseTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal period close template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedExposure() {
        return Math.round((floorValue - margin) * 100.0) / 100.0;
    }

    public SeasonalPeriodCloseTemplate copy() {
        return new SeasonalPeriodCloseTemplate(
                code,
                title,
                currency,
                interestRate,
                description,
                floorValue,
                windowDays,
                version,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
