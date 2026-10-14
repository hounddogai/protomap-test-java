package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.text.Text;

/** A tiered spend limit rule as the spend limit team keeps it. */
public final class TieredSpendLimitRule {
    private final String code;
    private final String name;
    private String country;
    private double interestRate;
    private final double amount;
    private double taxRate;
    private final double maximum;
    private int revision;
    private final int capacity;
    private String description;
    private TieredSpendLimitRuleStatus status;

    public TieredSpendLimitRule(
            String code,
            String name,
            String country,
            double interestRate,
            double amount,
            double taxRate,
            double maximum,
            int revision,
            int capacity,
            String description,
            TieredSpendLimitRuleStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.interestRate = interestRate;
        this.amount = amount;
        this.taxRate = taxRate;
        this.maximum = maximum;
        this.revision = revision;
        this.capacity = capacity;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getAmount() {
        return amount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TieredSpendLimitRuleStatus getStatus() {
        return status;
    }

    public void setStatus(TieredSpendLimitRuleStatus status) {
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

    public boolean canMoveTo(TieredSpendLimitRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TieredSpendLimitRuleStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == TieredSpendLimitRuleStatus.COMPLETED || next == TieredSpendLimitRuleStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredSpendLimitRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered spend limit rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netVolume() {
        return Math.round(((double) revision + maximum) * 100.0) / 100.0;
    }

    public TieredSpendLimitRule copy() {
        return new TieredSpendLimitRule(
                code,
                name,
                country,
                interestRate,
                amount,
                taxRate,
                maximum,
                revision,
                capacity,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
