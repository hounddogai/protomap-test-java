package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.text.Text;

/** A seasonal rating window. Its code is unique within a tenant. */
public final class SeasonalRatingWindow {
    private final String code;
    private final String title;
    private final int windowDays;
    private final int graceDays;
    private final int quantity;
    private final String country;
    private final int tenorDays;
    private final double interestRate;
    private final double weight;
    private SeasonalRatingWindowStatus status;

    public SeasonalRatingWindow(
            String code,
            String title,
            int windowDays,
            int graceDays,
            int quantity,
            String country,
            int tenorDays,
            double interestRate,
            double weight,
            SeasonalRatingWindowStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.graceDays = graceDays;
        this.quantity = quantity;
        this.country = country;
        this.tenorDays = tenorDays;
        this.interestRate = interestRate;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCountry() {
        return country;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getWeight() {
        return weight;
    }

    public SeasonalRatingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalRatingWindowStatus status) {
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

    public boolean canMoveTo(SeasonalRatingWindowStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalRatingWindowStatus.REJECTED;
            }
            case APPROVED -> {
                return next == SeasonalRatingWindowStatus.REJECTED || next == SeasonalRatingWindowStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == SeasonalRatingWindowStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalRatingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal rating window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedValue() {
        return Math.round((weight + interestRate) * 100.0) / 100.0;
    }

    public SeasonalRatingWindow copy() {
        return new SeasonalRatingWindow(
                code,
                title,
                windowDays,
                graceDays,
                quantity,
                country,
                tenorDays,
                interestRate,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
