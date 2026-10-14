package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.text.Text;

/** A credit line rule as the credit line team keeps it. */
public final class CreditLineRule {
    private String code;
    private final String name;
    private double score;
    private final double floorValue;
    private final String currency;
    private int capacity;
    private final double discount;
    private final int retries;
    private final String region;
    private final String description;
    private final int tenorDays;
    private CreditLineRuleStatus status;

    public CreditLineRule(
            String code,
            String name,
            double score,
            double floorValue,
            String currency,
            int capacity,
            double discount,
            int retries,
            String region,
            String description,
            int tenorDays,
            CreditLineRuleStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.floorValue = floorValue;
        this.currency = currency;
        this.capacity = capacity;
        this.discount = discount;
        this.retries = retries;
        this.region = region;
        this.description = description;
        this.tenorDays = tenorDays;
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

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCurrency() {
        return currency;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getDiscount() {
        return discount;
    }

    public int getRetries() {
        return retries;
    }

    public String getRegion() {
        return region;
    }

    public String getDescription() {
        return description;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public CreditLineRuleStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CreditLineRuleStatus.VALIDATED || next == CreditLineRuleStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CreditLineRuleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "credit line rule", code);
    }

    public double netExposure() {
        return Math.round((double) retries * discount * 100.0) / 100.0;
    }

    public CreditLineRule copy() {
        return new CreditLineRule(
                code,
                name,
                score,
                floorValue,
                currency,
                capacity,
                discount,
                retries,
                region,
                description,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
