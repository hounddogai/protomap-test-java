package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.text.Text;

/** A manual filing tier. Its code is unique within a tenant. */
public final class ManualFilingTier {
    private final String code;
    private final String name;
    private final double threshold;
    private final int bookingDate;
    private final int quantity;
    private final String channel;
    private final double budget;
    private final double weight;
    private ManualFilingTierStatus status;

    public ManualFilingTier(
            String code,
            String name,
            double threshold,
            int bookingDate,
            int quantity,
            String channel,
            double budget,
            double weight,
            ManualFilingTierStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.bookingDate = bookingDate;
        this.quantity = quantity;
        this.channel = channel;
        this.budget = budget;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getChannel() {
        return channel;
    }

    public double getBudget() {
        return budget;
    }

    public double getWeight() {
        return weight;
    }

    public ManualFilingTierStatus getStatus() {
        return status;
    }

    public void setStatus(ManualFilingTierStatus status) {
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

    public boolean canMoveTo(ManualFilingTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualFilingTierStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ManualFilingTierStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ManualFilingTierStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualFilingTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual filing tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual filing tier", code);
    }

    public double adjustedExposure() {
        return Math.round((budget + threshold) * 100.0) / 100.0;
    }

    public ManualFilingTier copy() {
        return new ManualFilingTier(code, name, threshold, bookingDate, quantity, channel, budget, weight, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
