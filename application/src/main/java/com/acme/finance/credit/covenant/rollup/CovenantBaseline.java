package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.text.Text;

/** A covenant baseline as the covenant team keeps it. */
public final class CovenantBaseline {
    private String code;
    private String name;
    private final double interestRate;
    private final String externalRef;
    private double minimum;
    private double amount;
    private final int graceDays;
    private final double exposure;
    private CovenantBaselineStatus status;

    public CovenantBaseline(
            String code,
            String name,
            double interestRate,
            String externalRef,
            double minimum,
            double amount,
            int graceDays,
            double exposure,
            CovenantBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.externalRef = externalRef;
        this.minimum = minimum;
        this.amount = amount;
        this.graceDays = graceDays;
        this.exposure = exposure;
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

    public double getInterestRate() {
        return interestRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getExposure() {
        return exposure;
    }

    public CovenantBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantBaselineStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CovenantBaselineStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CovenantBaselineStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CovenantBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedExposure() {
        return Math.round((minimum + amount) * 100.0) / 100.0;
    }

    public CovenantBaseline copy() {
        return new CovenantBaseline(
                code,
                name,
                interestRate,
                externalRef,
                minimum,
                amount,
                graceDays,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
