package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.text.Text;

/** One capital call forecast, with what the planners need to act on it. */
public final class CapitalCallForecast {
    private String code;
    private String label;
    private int startsAt;
    private double ceiling;
    private String glAccount;
    private final int tenorDays;
    private String region;
    private final int windowDays;
    private final int updatedAt;
    private CapitalCallForecastStatus status;

    public CapitalCallForecast(
            String code,
            String label,
            int startsAt,
            double ceiling,
            String glAccount,
            int tenorDays,
            String region,
            int windowDays,
            int updatedAt,
            CapitalCallForecastStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.ceiling = ceiling;
        this.glAccount = glAccount;
        this.tenorDays = tenorDays;
        this.region = region;
        this.windowDays = windowDays;
        this.updatedAt = updatedAt;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public CapitalCallForecastStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallForecastStatus status) {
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

    public boolean canMoveTo(CapitalCallForecastStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CapitalCallForecastStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CapitalCallForecastStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "capital call forecast", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) windowDays + ceiling) * 100.0) / 100.0;
    }

    public CapitalCallForecast copy() {
        return new CapitalCallForecast(
                code,
                label,
                startsAt,
                ceiling,
                glAccount,
                tenorDays,
                region,
                windowDays,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
