package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.text.Text;

/** The record of a rating snapshot and its current status. */
public final class RatingSnapshot {
    private String code;
    private final String name;
    private String timezone;
    private int valueDate;
    private final double amount;
    private String currency;
    private double threshold;
    private RatingSnapshotStatus status;

    public RatingSnapshot(
            String code,
            String name,
            String timezone,
            int valueDate,
            double amount,
            String currency,
            double threshold,
            RatingSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.valueDate = valueDate;
        this.amount = amount;
        this.currency = currency;
        this.threshold = threshold;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public RatingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RatingSnapshotStatus status) {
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

    public boolean canMoveTo(RatingSnapshotStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RatingSnapshotStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RatingSnapshotStatus.REOPENED || next == RatingSnapshotStatus.ARCHIVED;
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

    public void moveTo(RatingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedExposure() {
        return Math.round(threshold * (double) valueDate * 100.0) / 100.0;
    }

    public RatingSnapshot copy() {
        return new RatingSnapshot(code, name, timezone, valueDate, amount, currency, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
