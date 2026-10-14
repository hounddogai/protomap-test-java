package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled forecast group and its current status. */
public final class ScheduledForecastGroup {
    private String code;
    private final String label;
    private String fiscalPeriod;
    private final double budget;
    private final double interestRate;
    private final int sequence;
    private String locale;
    private final String checksum;
    private ScheduledForecastGroupStatus status;

    public ScheduledForecastGroup(
            String code,
            String label,
            String fiscalPeriod,
            double budget,
            double interestRate,
            int sequence,
            String locale,
            String checksum,
            ScheduledForecastGroupStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.budget = budget;
        this.interestRate = interestRate;
        this.sequence = sequence;
        this.locale = locale;
        this.checksum = checksum;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getBudget() {
        return budget;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getChecksum() {
        return checksum;
    }

    public ScheduledForecastGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledForecastGroupStatus status) {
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

    public boolean canMoveTo(ScheduledForecastGroupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ScheduledForecastGroupStatus.RESOLVED || next == ScheduledForecastGroupStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == ScheduledForecastGroupStatus.REOPENED || next == ScheduledForecastGroupStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledForecastGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled forecast group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled forecast group", code);
    }

    public double projectedVolume() {
        return Math.round((budget + (double) sequence) * 100.0) / 100.0;
    }

    public ScheduledForecastGroup copy() {
        return new ScheduledForecastGroup(
                code,
                label,
                fiscalPeriod,
                budget,
                interestRate,
                sequence,
                locale,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
