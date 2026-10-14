package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.text.Text;

/** One weighted policy breach assignment, with what the planners need to act on it. */
public final class WeightedPolicyBreachAssignment {
    private String code;
    private String label;
    private final int bookingDate;
    private final String country;
    private final double fxRate;
    private WeightedPolicyBreachAssignmentStatus status;

    public WeightedPolicyBreachAssignment(
            String code,
            String label,
            int bookingDate,
            String country,
            double fxRate,
            WeightedPolicyBreachAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.country = country;
        this.fxRate = fxRate;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getCountry() {
        return country;
    }

    public double getFxRate() {
        return fxRate;
    }

    public WeightedPolicyBreachAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPolicyBreachAssignmentStatus status) {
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

    public boolean canMoveTo(WeightedPolicyBreachAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == WeightedPolicyBreachAssignmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedPolicyBreachAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted policy breach assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round(((double) bookingDate + fxRate) * 100.0) / 100.0;
    }

    public WeightedPolicyBreachAssignment copy() {
        return new WeightedPolicyBreachAssignment(code, label, bookingDate, country, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
