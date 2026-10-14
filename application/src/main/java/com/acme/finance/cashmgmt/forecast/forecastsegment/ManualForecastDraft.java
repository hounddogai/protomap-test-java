package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;

/** The record of a manual forecast draft and its current status. */
public final class ManualForecastDraft {
    private final String code;
    private String name;
    private final String externalRef;
    private String counterparty;
    private int limit;
    private double interestRate;
    private final String region;
    private final boolean archived;
    private ManualForecastDraftStatus status;

    public ManualForecastDraft(
            String code,
            String name,
            String externalRef,
            String counterparty,
            int limit,
            double interestRate,
            String region,
            boolean archived,
            ManualForecastDraftStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.counterparty = counterparty;
        this.limit = limit;
        this.interestRate = interestRate;
        this.region = region;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getRegion() {
        return region;
    }

    public boolean isArchived() {
        return archived;
    }

    public ManualForecastDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ManualForecastDraftStatus status) {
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

    public boolean canMoveTo(ManualForecastDraftStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ManualForecastDraftStatus.REJECTED || next == ManualForecastDraftStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ManualForecastDraftStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ManualForecastDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual forecast draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual forecast draft", code);
    }

    public double weightedLoad() {
        return Math.round((interestRate - (double) limit) * 100.0) / 100.0;
    }

    public ManualForecastDraft copy() {
        return new ManualForecastDraft(
                code,
                name,
                externalRef,
                counterparty,
                limit,
                interestRate,
                region,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
