package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.text.Text;

/** A rolling payment schedule override as the payment schedule team keeps it. */
public final class RollingPaymentScheduleOverride {
    private final String code;
    private final String title;
    private final int priority;
    private final int capacity;
    private int createdAt;
    private final double discount;
    private final double weight;
    private final double ceiling;
    private final String currency;
    private final String region;
    private RollingPaymentScheduleOverrideStatus status;

    public RollingPaymentScheduleOverride(
            String code,
            String title,
            int priority,
            int capacity,
            int createdAt,
            double discount,
            double weight,
            double ceiling,
            String currency,
            String region,
            RollingPaymentScheduleOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.capacity = capacity;
        this.createdAt = createdAt;
        this.discount = discount;
        this.weight = weight;
        this.ceiling = ceiling;
        this.currency = currency;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getDiscount() {
        return discount;
    }

    public double getWeight() {
        return weight;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCurrency() {
        return currency;
    }

    public String getRegion() {
        return region;
    }

    public RollingPaymentScheduleOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(RollingPaymentScheduleOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingPaymentScheduleOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == RollingPaymentScheduleOverrideStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RollingPaymentScheduleOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling payment schedule override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedVolume() {
        return Math.round((discount + (double) priority) * 100.0) / 100.0;
    }

    public RollingPaymentScheduleOverride copy() {
        return new RollingPaymentScheduleOverride(
                code,
                title,
                priority,
                capacity,
                createdAt,
                discount,
                weight,
                ceiling,
                currency,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
