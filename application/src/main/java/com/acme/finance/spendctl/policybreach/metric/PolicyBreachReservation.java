package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.text.Text;

/** One policy breach reservation, with what the planners need to act on it. */
public final class PolicyBreachReservation {
    private final String code;
    private String label;
    private final int limit;
    private final double rate;
    private String counterparty;
    private final boolean approved;
    private final double minimum;
    private final double principal;
    private final int graceDays;
    private PolicyBreachReservationStatus status;

    public PolicyBreachReservation(
            String code,
            String label,
            int limit,
            double rate,
            String counterparty,
            boolean approved,
            double minimum,
            double principal,
            int graceDays,
            PolicyBreachReservationStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.rate = rate;
        this.counterparty = counterparty;
        this.approved = approved;
        this.minimum = minimum;
        this.principal = principal;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLimit() {
        return limit;
    }

    public double getRate() {
        return rate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public PolicyBreachReservationStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachReservationStatus status) {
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

    public boolean canMoveTo(PolicyBreachReservationStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PolicyBreachReservationStatus.DRAINING;
            }
            case READY -> {
                return next == PolicyBreachReservationStatus.DRAINING || next == PolicyBreachReservationStatus.STOPPED;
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

    public void moveTo(PolicyBreachReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "policy breach reservation", code);
    }

    public double netExposure() {
        return Math.round((principal - minimum) * 100.0) / 100.0;
    }

    public PolicyBreachReservation copy() {
        return new PolicyBreachReservation(
                code,
                label,
                limit,
                rate,
                counterparty,
                approved,
                minimum,
                principal,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
