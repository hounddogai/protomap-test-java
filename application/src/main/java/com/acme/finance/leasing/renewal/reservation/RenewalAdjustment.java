package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A renewal adjustment. Its code is unique within a tenant. */
public final class RenewalAdjustment {
    private final String code;
    private final String title;
    private final double interestRate;
    private String country;
    private double discount;
    private final Map<String, String> attributes;
    private double weight;
    private final double fxRate;
    private int startsAt;
    private final int windowDays;
    private String channel;
    private RenewalAdjustmentStatus status;

    public RenewalAdjustment(
            String code,
            String title,
            double interestRate,
            String country,
            double discount,
            Map<String, String> attributes,
            double weight,
            double fxRate,
            int startsAt,
            int windowDays,
            String channel,
            RenewalAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.country = country;
        this.discount = discount;
        this.attributes = attributes;
        this.weight = weight;
        this.fxRate = fxRate;
        this.startsAt = startsAt;
        this.windowDays = windowDays;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public RenewalAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalAdjustmentStatus status) {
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

    public boolean canMoveTo(RenewalAdjustmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RenewalAdjustmentStatus.REOPENED || next == RenewalAdjustmentStatus.ARCHIVED;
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

    public void moveTo(RenewalAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedTotal() {
        return Math.round((interestRate - fxRate) * 100.0) / 100.0;
    }

    public RenewalAdjustment copy() {
        return new RenewalAdjustment(
                code,
                title,
                interestRate,
                country,
                discount,
                attributes,
                weight,
                fxRate,
                startsAt,
                windowDays,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
