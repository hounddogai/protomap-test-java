package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.text.Text;

/** A rating baseline as the rating team keeps it. */
public final class RatingBaseline {
    private String code;
    private final String name;
    private final double rate;
    private final int tenorDays;
    private final String summary;
    private final String unit;
    private final String country;
    private final String ownerId;
    private RatingBaselineStatus status;

    public RatingBaseline(
            String code,
            String name,
            double rate,
            int tenorDays,
            String summary,
            String unit,
            String country,
            String ownerId,
            RatingBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.tenorDays = tenorDays;
        this.summary = summary;
        this.unit = unit;
        this.country = country;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSummary() {
        return summary;
    }

    public String getUnit() {
        return unit;
    }

    public String getCountry() {
        return country;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public RatingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(RatingBaselineStatus status) {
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

    public boolean canMoveTo(RatingBaselineStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RatingBaselineStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RatingBaselineStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RatingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) tenorDays - rate) * 100.0) / 100.0;
    }

    public RatingBaseline copy() {
        return new RatingBaseline(code, name, rate, tenorDays, summary, unit, country, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
