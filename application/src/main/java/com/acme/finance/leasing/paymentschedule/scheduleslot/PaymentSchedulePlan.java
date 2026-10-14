package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;

/** A payment schedule plan. Its code is unique within a tenant. */
public final class PaymentSchedulePlan {
    private final String code;
    private final String name;
    private final double weight;
    private final double fxRate;
    private final double ratio;
    private final int tenorDays;
    private final String description;
    private final int durationMinutes;
    private PaymentSchedulePlanStatus status;

    public PaymentSchedulePlan(
            String code,
            String name,
            double weight,
            double fxRate,
            double ratio,
            int tenorDays,
            String description,
            int durationMinutes,
            PaymentSchedulePlanStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.fxRate = fxRate;
        this.ratio = ratio;
        this.tenorDays = tenorDays;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getRatio() {
        return ratio;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public PaymentSchedulePlanStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentSchedulePlanStatus status) {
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

    public boolean canMoveTo(PaymentSchedulePlanStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PaymentSchedulePlanStatus.ACTIVE || next == PaymentSchedulePlanStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PaymentSchedulePlanStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PaymentSchedulePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "payment schedule plan", code);
    }

    public double netValue() {
        return Math.round((weight + (double) durationMinutes) * 100.0) / 100.0;
    }

    public PaymentSchedulePlan copy() {
        return new PaymentSchedulePlan(
                code,
                name,
                weight,
                fxRate,
                ratio,
                tenorDays,
                description,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
