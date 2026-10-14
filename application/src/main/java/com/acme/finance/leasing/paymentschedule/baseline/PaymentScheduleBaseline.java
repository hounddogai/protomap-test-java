package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.text.Text;

/** A payment schedule baseline. Its code is unique within a tenant. */
public final class PaymentScheduleBaseline {
    private String code;
    private String name;
    private final String externalRef;
    private final double weight;
    private int endsAt;
    private PaymentScheduleBaselineStatus status;

    public PaymentScheduleBaseline(
            String code,
            String name,
            String externalRef,
            double weight,
            int endsAt,
            PaymentScheduleBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.weight = weight;
        this.endsAt = endsAt;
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

    public String getExternalRef() {
        return externalRef;
    }

    public double getWeight() {
        return weight;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public PaymentScheduleBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleBaselineStatus status) {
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

    public boolean canMoveTo(PaymentScheduleBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PaymentScheduleBaselineStatus.READY || next == PaymentScheduleBaselineStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PaymentScheduleBaselineStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) endsAt + weight) * 100.0) / 100.0;
    }

    public PaymentScheduleBaseline copy() {
        return new PaymentScheduleBaseline(code, name, externalRef, weight, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
