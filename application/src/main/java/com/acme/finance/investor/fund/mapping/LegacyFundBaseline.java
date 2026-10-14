package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.text.Text;

/** One legacy fund baseline, with what the planners need to act on it. */
public final class LegacyFundBaseline {
    private final String code;
    private final String title;
    private final double taxRate;
    private int version;
    private final double budget;
    private final int capacity;
    private final double interestRate;
    private LegacyFundBaselineStatus status;

    public LegacyFundBaseline(
            String code,
            String title,
            double taxRate,
            int version,
            double budget,
            int capacity,
            double interestRate,
            LegacyFundBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.version = version;
        this.budget = budget;
        this.capacity = capacity;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getBudget() {
        return budget;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public LegacyFundBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyFundBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyFundBaselineStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == LegacyFundBaselineStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == LegacyFundBaselineStatus.COMPLETED || next == LegacyFundBaselineStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == LegacyFundBaselineStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LegacyFundBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy fund baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveValue() {
        return Math.round((budget + interestRate) * 100.0) / 100.0;
    }

    public LegacyFundBaseline copy() {
        return new LegacyFundBaseline(code, title, taxRate, version, budget, capacity, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
