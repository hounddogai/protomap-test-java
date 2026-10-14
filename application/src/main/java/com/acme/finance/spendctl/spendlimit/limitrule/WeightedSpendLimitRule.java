package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.text.Text;

/** A weighted spend limit rule as the spend limit team keeps it. */
public final class WeightedSpendLimitRule {
    private final String code;
    private String label;
    private int priority;
    private final double ceiling;
    private String country;
    private int expiresAt;
    private final int bookingDate;
    private final boolean active;
    private WeightedSpendLimitRuleStatus status;

    public WeightedSpendLimitRule(
            String code,
            String label,
            int priority,
            double ceiling,
            String country,
            int expiresAt,
            int bookingDate,
            boolean active,
            WeightedSpendLimitRuleStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.ceiling = ceiling;
        this.country = country;
        this.expiresAt = expiresAt;
        this.bookingDate = bookingDate;
        this.active = active;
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

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isActive() {
        return active;
    }

    public WeightedSpendLimitRuleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedSpendLimitRuleStatus status) {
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

    public boolean canMoveTo(WeightedSpendLimitRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WeightedSpendLimitRuleStatus.APPROVED;
            }
            case APPROVED -> {
                return next == WeightedSpendLimitRuleStatus.REJECTED || next == WeightedSpendLimitRuleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedSpendLimitRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted spend limit rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted spend limit rule", code);
    }

    public double netTotal() {
        return Math.round(((double) expiresAt + (double) bookingDate) * 100.0) / 100.0;
    }

    public WeightedSpendLimitRule copy() {
        return new WeightedSpendLimitRule(
                code,
                label,
                priority,
                ceiling,
                country,
                expiresAt,
                bookingDate,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
