package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.text.Text;

/** The record of a spend limit preference and its current status. */
public final class SpendLimitPreference {
    private final String code;
    private final String title;
    private String ownerId;
    private final double margin;
    private int tenorDays;
    private final double discount;
    private final String summary;
    private final String currency;
    private final double floorValue;
    private final double rate;
    private final String category;
    private SpendLimitPreferenceStatus status;

    public SpendLimitPreference(
            String code,
            String title,
            String ownerId,
            double margin,
            int tenorDays,
            double discount,
            String summary,
            String currency,
            double floorValue,
            double rate,
            String category,
            SpendLimitPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.margin = margin;
        this.tenorDays = tenorDays;
        this.discount = discount;
        this.summary = summary;
        this.currency = currency;
        this.floorValue = floorValue;
        this.rate = rate;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getMargin() {
        return margin;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getDiscount() {
        return discount;
    }

    public String getSummary() {
        return summary;
    }

    public String getCurrency() {
        return currency;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getRate() {
        return rate;
    }

    public String getCategory() {
        return category;
    }

    public SpendLimitPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitPreferenceStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SpendLimitPreferenceStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == SpendLimitPreferenceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveVolume() {
        return Math.round((rate - discount) * 100.0) / 100.0;
    }

    public SpendLimitPreference copy() {
        return new SpendLimitPreference(
                code,
                title,
                ownerId,
                margin,
                tenorDays,
                discount,
                summary,
                currency,
                floorValue,
                rate,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
