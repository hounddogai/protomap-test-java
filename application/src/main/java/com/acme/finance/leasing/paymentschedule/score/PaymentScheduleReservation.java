package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.text.Text;

/** A payment schedule reservation. Its code is unique within a tenant. */
public final class PaymentScheduleReservation {
    private final String code;
    private final String title;
    private final String fiscalPeriod;
    private final double ceiling;
    private final String label;
    private final int retries;
    private final double principal;
    private final int graceDays;
    private final String externalRef;
    private final double rate;
    private PaymentScheduleReservationStatus status;

    public PaymentScheduleReservation(
            String code,
            String title,
            String fiscalPeriod,
            double ceiling,
            String label,
            int retries,
            double principal,
            int graceDays,
            String externalRef,
            double rate,
            PaymentScheduleReservationStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.ceiling = ceiling;
        this.label = label;
        this.retries = retries;
        this.principal = principal;
        this.graceDays = graceDays;
        this.externalRef = externalRef;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getRate() {
        return rate;
    }

    public PaymentScheduleReservationStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleReservationStatus status) {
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

    public boolean canMoveTo(PaymentScheduleReservationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PaymentScheduleReservationStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PaymentScheduleReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "payment schedule reservation", code);
    }

    public double projectedLoad() {
        return Math.round(ceiling * (double) graceDays * 100.0) / 100.0;
    }

    public PaymentScheduleReservation copy() {
        return new PaymentScheduleReservation(
                code,
                title,
                fiscalPeriod,
                ceiling,
                label,
                retries,
                principal,
                graceDays,
                externalRef,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
