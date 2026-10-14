package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.text.Text;

/** The record of a batched rating adjustment and its current status. */
public final class BatchedRatingAdjustment {
    private final String code;
    private final String name;
    private final int windowDays;
    private final double ceiling;
    private final String timezone;
    private final double interestRate;
    private final double discount;
    private final int valueDate;
    private final boolean active;
    private BatchedRatingAdjustmentStatus status;

    public BatchedRatingAdjustment(
            String code,
            String name,
            int windowDays,
            double ceiling,
            String timezone,
            double interestRate,
            double discount,
            int valueDate,
            boolean active,
            BatchedRatingAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.ceiling = ceiling;
        this.timezone = timezone;
        this.interestRate = interestRate;
        this.discount = discount;
        this.valueDate = valueDate;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getDiscount() {
        return discount;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public BatchedRatingAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedRatingAdjustmentStatus status) {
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

    public boolean canMoveTo(BatchedRatingAdjustmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == BatchedRatingAdjustmentStatus.PUBLISHED || next == BatchedRatingAdjustmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == BatchedRatingAdjustmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedRatingAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched rating adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedExposure() {
        return Math.round(((double) windowDays - discount) * 100.0) / 100.0;
    }

    public BatchedRatingAdjustment copy() {
        return new BatchedRatingAdjustment(
                code,
                name,
                windowDays,
                ceiling,
                timezone,
                interestRate,
                discount,
                valueDate,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
