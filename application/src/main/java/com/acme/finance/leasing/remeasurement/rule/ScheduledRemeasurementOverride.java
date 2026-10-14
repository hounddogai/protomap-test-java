package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;

/** A scheduled remeasurement override. Its code is unique within a tenant. */
public final class ScheduledRemeasurementOverride {
    private final String code;
    private final String name;
    private final boolean archived;
    private final double amount;
    private int expiresAt;
    private final double weight;
    private final double interestRate;
    private final String country;
    private ScheduledRemeasurementOverrideStatus status;

    public ScheduledRemeasurementOverride(
            String code,
            String name,
            boolean archived,
            double amount,
            int expiresAt,
            double weight,
            double interestRate,
            String country,
            ScheduledRemeasurementOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.amount = amount;
        this.expiresAt = expiresAt;
        this.weight = weight;
        this.interestRate = interestRate;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getAmount() {
        return amount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getWeight() {
        return weight;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCountry() {
        return country;
    }

    public ScheduledRemeasurementOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledRemeasurementOverrideStatus status) {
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

    public boolean canMoveTo(ScheduledRemeasurementOverrideStatus next) {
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
                return next == ScheduledRemeasurementOverrideStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ScheduledRemeasurementOverrideStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledRemeasurementOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled remeasurement override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedTotal() {
        return Math.round((weight + amount) * 100.0) / 100.0;
    }

    public ScheduledRemeasurementOverride copy() {
        return new ScheduledRemeasurementOverride(
                code,
                name,
                archived,
                amount,
                expiresAt,
                weight,
                interestRate,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
