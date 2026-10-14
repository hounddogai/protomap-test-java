package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.text.Text;

/** One global renewal reservation, with what the planners need to act on it. */
public final class GlobalRenewalReservation {
    private String code;
    private String label;
    private double rate;
    private final String currency;
    private final boolean pinned;
    private GlobalRenewalReservationStatus status;

    public GlobalRenewalReservation(
            String code,
            String label,
            double rate,
            String currency,
            boolean pinned,
            GlobalRenewalReservationStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.currency = currency;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isPinned() {
        return pinned;
    }

    public GlobalRenewalReservationStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalRenewalReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalRenewalReservationStatus next) {
        switch (status) {
            case NEW -> {
                return next == GlobalRenewalReservationStatus.QUEUED || next == GlobalRenewalReservationStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == GlobalRenewalReservationStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalRenewalReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global renewal reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global renewal reservation", code);
    }

    public double measuredValue() {
        return rate;
    }

    public GlobalRenewalReservation copy() {
        return new GlobalRenewalReservation(code, label, rate, currency, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
