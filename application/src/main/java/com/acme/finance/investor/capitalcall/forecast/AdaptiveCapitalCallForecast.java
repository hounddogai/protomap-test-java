package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.text.Text;

/** A adaptive capital call forecast as the capital call team keeps it. */
public final class AdaptiveCapitalCallForecast {
    private String code;
    private String title;
    private final int tenorDays;
    private final double fxRate;
    private int attempts;
    private String checksum;
    private int graceDays;
    private final double discount;
    private AdaptiveCapitalCallForecastStatus status;

    public AdaptiveCapitalCallForecast(
            String code,
            String title,
            int tenorDays,
            double fxRate,
            int attempts,
            String checksum,
            int graceDays,
            double discount,
            AdaptiveCapitalCallForecastStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.fxRate = fxRate;
        this.attempts = attempts;
        this.checksum = checksum;
        this.graceDays = graceDays;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getDiscount() {
        return discount;
    }

    public AdaptiveCapitalCallForecastStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCapitalCallForecastStatus status) {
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

    public boolean canMoveTo(AdaptiveCapitalCallForecastStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == AdaptiveCapitalCallForecastStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == AdaptiveCapitalCallForecastStatus.REOPENED || next == AdaptiveCapitalCallForecastStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == AdaptiveCapitalCallForecastStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveCapitalCallForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive capital call forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "adaptive capital call forecast", code);
    }

    public double projectedVolume() {
        return Math.round(fxRate * (double) attempts * 100.0) / 100.0;
    }

    public AdaptiveCapitalCallForecast copy() {
        return new AdaptiveCapitalCallForecast(
                code,
                title,
                tenorDays,
                fxRate,
                attempts,
                checksum,
                graceDays,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
