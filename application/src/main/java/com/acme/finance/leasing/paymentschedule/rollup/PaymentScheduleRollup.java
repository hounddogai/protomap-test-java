package com.acme.finance.leasing.paymentschedule.rollup;

import com.acme.finance.kit.text.Text;

/** A payment schedule rollup as the payment schedule team keeps it. */
public final class PaymentScheduleRollup {
    private final String code;
    private final String title;
    private final double interestRate;
    private final double floorValue;
    private final String segment;
    private final double margin;
    private final int durationMinutes;
    private final double maximum;
    private final double cost;
    private PaymentScheduleRollupStatus status;

    public PaymentScheduleRollup(
            String code,
            String title,
            double interestRate,
            double floorValue,
            String segment,
            double margin,
            int durationMinutes,
            double maximum,
            double cost,
            PaymentScheduleRollupStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.floorValue = floorValue;
        this.segment = segment;
        this.margin = margin;
        this.durationMinutes = durationMinutes;
        this.maximum = maximum;
        this.cost = cost;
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

    public double getFloorValue() {
        return floorValue;
    }

    public String getSegment() {
        return segment;
    }

    public double getMargin() {
        return margin;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getCost() {
        return cost;
    }

    public PaymentScheduleRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PaymentScheduleRollupStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PaymentScheduleRollupStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PaymentScheduleRollupStatus.COMPLETED || next == PaymentScheduleRollupStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedExposure() {
        return Math.round(cost * interestRate * 100.0) / 100.0;
    }

    public PaymentScheduleRollup copy() {
        return new PaymentScheduleRollup(
                code,
                title,
                interestRate,
                floorValue,
                segment,
                margin,
                durationMinutes,
                maximum,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
