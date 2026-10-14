package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.text.Text;

/** A policy breach assignment as the policy breach team keeps it. */
public final class PolicyBreachAssignment {
    private String code;
    private final String title;
    private final String country;
    private int version;
    private int retries;
    private final double budget;
    private double rate;
    private final int graceDays;
    private String unit;
    private final double taxRate;
    private final double amount;
    private PolicyBreachAssignmentStatus status;

    public PolicyBreachAssignment(
            String code,
            String title,
            String country,
            int version,
            int retries,
            double budget,
            double rate,
            int graceDays,
            String unit,
            double taxRate,
            double amount,
            PolicyBreachAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.version = version;
        this.retries = retries;
        this.budget = budget;
        this.rate = rate;
        this.graceDays = graceDays;
        this.unit = unit;
        this.taxRate = taxRate;
        this.amount = amount;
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

    public String getCountry() {
        return country;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getBudget() {
        return budget;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getAmount() {
        return amount;
    }

    public PolicyBreachAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachAssignmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PolicyBreachAssignmentStatus.REVOKED || next == PolicyBreachAssignmentStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round(amount * budget * 100.0) / 100.0;
    }

    public PolicyBreachAssignment copy() {
        return new PolicyBreachAssignment(
                code,
                title,
                country,
                version,
                retries,
                budget,
                rate,
                graceDays,
                unit,
                taxRate,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
