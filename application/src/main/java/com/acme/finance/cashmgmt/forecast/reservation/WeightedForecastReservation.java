package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a weighted forecast reservation and its current status. */
public final class WeightedForecastReservation {
    private String code;
    private final String label;
    private double amount;
    private String externalRef;
    private final int durationMinutes;
    private final List<String> tags;
    private final double discount;
    private final String channel;
    private final String reviewer;
    private WeightedForecastReservationStatus status;

    public WeightedForecastReservation(
            String code,
            String label,
            double amount,
            String externalRef,
            int durationMinutes,
            List<String> tags,
            double discount,
            String channel,
            String reviewer,
            WeightedForecastReservationStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.externalRef = externalRef;
        this.durationMinutes = durationMinutes;
        this.tags = tags;
        this.discount = discount;
        this.channel = channel;
        this.reviewer = reviewer;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getDiscount() {
        return discount;
    }

    public String getChannel() {
        return channel;
    }

    public String getReviewer() {
        return reviewer;
    }

    public WeightedForecastReservationStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedForecastReservationStatus status) {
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

    public boolean canMoveTo(WeightedForecastReservationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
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
                return next == WeightedForecastReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedForecastReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted forecast reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(discount * amount * 100.0) / 100.0;
    }

    public WeightedForecastReservation copy() {
        return new WeightedForecastReservation(
                code,
                label,
                amount,
                externalRef,
                durationMinutes,
                tags,
                discount,
                channel,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
