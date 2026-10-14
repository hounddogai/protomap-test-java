package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.text.Text;

/** One covenant rollup, with what the planners need to act on it. */
public final class CovenantRollup {
    private final String code;
    private final String name;
    private String phone;
    private final double ceiling;
    private double interestRate;
    private String currency;
    private CovenantRollupStatus status;

    public CovenantRollup(
            String code,
            String name,
            String phone,
            double ceiling,
            double interestRate,
            String currency,
            CovenantRollupStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.ceiling = ceiling;
        this.interestRate = interestRate;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public CovenantRollupStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantRollupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CovenantRollupStatus.RESOLVED || next == CovenantRollupStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CovenantRollupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CovenantRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round((interestRate + ceiling) * 100.0) / 100.0;
    }

    public CovenantRollup copy() {
        return new CovenantRollup(code, name, phone, ceiling, interestRate, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
