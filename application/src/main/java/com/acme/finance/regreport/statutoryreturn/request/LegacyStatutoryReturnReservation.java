package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a legacy statutory return reservation and its current status. */
public final class LegacyStatutoryReturnReservation {
    private String code;
    private String name;
    private final String country;
    private final double maximum;
    private final double fxRate;
    private final List<String> tags;
    private double budget;
    private final String channel;
    private final double cost;
    private final int valueDate;
    private LegacyStatutoryReturnReservationStatus status;

    public LegacyStatutoryReturnReservation(
            String code,
            String name,
            String country,
            double maximum,
            double fxRate,
            List<String> tags,
            double budget,
            String channel,
            double cost,
            int valueDate,
            LegacyStatutoryReturnReservationStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.maximum = maximum;
        this.fxRate = fxRate;
        this.tags = tags;
        this.budget = budget;
        this.channel = channel;
        this.cost = cost;
        this.valueDate = valueDate;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getChannel() {
        return channel;
    }

    public double getCost() {
        return cost;
    }

    public int getValueDate() {
        return valueDate;
    }

    public LegacyStatutoryReturnReservationStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyStatutoryReturnReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyStatutoryReturnReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LegacyStatutoryReturnReservationStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyStatutoryReturnReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy statutory return reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedExposure() {
        return Math.round((maximum + fxRate) * 100.0) / 100.0;
    }

    public LegacyStatutoryReturnReservation copy() {
        return new LegacyStatutoryReturnReservation(
                code,
                name,
                country,
                maximum,
                fxRate,
                tags,
                budget,
                channel,
                cost,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
