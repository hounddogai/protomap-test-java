package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule threshold and its current status. */
public final class PaymentScheduleThreshold {
    private String code;
    private String title;
    private final double cost;
    private String locale;
    private final int attempts;
    private final double ratio;
    private PaymentScheduleThresholdStatus status;

    public PaymentScheduleThreshold(
            String code,
            String title,
            double cost,
            String locale,
            int attempts,
            double ratio,
            PaymentScheduleThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.locale = locale;
        this.attempts = attempts;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCost() {
        return cost;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getRatio() {
        return ratio;
    }

    public PaymentScheduleThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleThresholdStatus status) {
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

    public boolean canMoveTo(PaymentScheduleThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PaymentScheduleThresholdStatus.READY || next == PaymentScheduleThresholdStatus.STOPPED;
            }
            case WARMING -> {
                return next == PaymentScheduleThresholdStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "payment schedule threshold", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) attempts + ratio) * 100.0) / 100.0;
    }

    public PaymentScheduleThreshold copy() {
        return new PaymentScheduleThreshold(code, title, cost, locale, attempts, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
