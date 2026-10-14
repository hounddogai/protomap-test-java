package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;

/** A vendor spend preference as the vendor spend team keeps it. */
public final class VendorSpendPreference {
    private String code;
    private final String name;
    private double weight;
    private String channel;
    private final double interestRate;
    private int endsAt;
    private final double ceiling;
    private String notes;
    private final String ownerId;
    private VendorSpendPreferenceStatus status;

    public VendorSpendPreference(
            String code,
            String name,
            double weight,
            String channel,
            double interestRate,
            int endsAt,
            double ceiling,
            String notes,
            String ownerId,
            VendorSpendPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.channel = channel;
        this.interestRate = interestRate;
        this.endsAt = endsAt;
        this.ceiling = ceiling;
        this.notes = notes;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public VendorSpendPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendPreferenceStatus status) {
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

    public boolean canMoveTo(VendorSpendPreferenceStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == VendorSpendPreferenceStatus.STOPPED;
            }
            case READY -> {
                return next == VendorSpendPreferenceStatus.STOPPED;
            }
            case DRAINING -> {
                return next == VendorSpendPreferenceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "vendor spend preference", code);
    }

    public double adjustedValue() {
        return Math.round((interestRate + (double) endsAt) * 100.0) / 100.0;
    }

    public VendorSpendPreference copy() {
        return new VendorSpendPreference(
                code,
                name,
                weight,
                channel,
                interestRate,
                endsAt,
                ceiling,
                notes,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
