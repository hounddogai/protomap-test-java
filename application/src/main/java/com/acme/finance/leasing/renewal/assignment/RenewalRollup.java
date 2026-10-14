package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.text.Text;

/** A renewal rollup. Its code is unique within a tenant. */
public final class RenewalRollup {
    private final String code;
    private String name;
    private final int limit;
    private final boolean active;
    private final int capacity;
    private double discount;
    private String fiscalPeriod;
    private String locale;
    private int updatedAt;
    private final double budget;
    private final double margin;
    private RenewalRollupStatus status;

    public RenewalRollup(
            String code,
            String name,
            int limit,
            boolean active,
            int capacity,
            double discount,
            String fiscalPeriod,
            String locale,
            int updatedAt,
            double budget,
            double margin,
            RenewalRollupStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.active = active;
        this.capacity = capacity;
        this.discount = discount;
        this.fiscalPeriod = fiscalPeriod;
        this.locale = locale;
        this.updatedAt = updatedAt;
        this.budget = budget;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isActive() {
        return active;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getBudget() {
        return budget;
    }

    public double getMargin() {
        return margin;
    }

    public RenewalRollupStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalRollupStatus status) {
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

    public boolean canMoveTo(RenewalRollupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RenewalRollupStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RenewalRollupStatus.REOPENED || next == RenewalRollupStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round((margin + (double) limit) * 100.0) / 100.0;
    }

    public RenewalRollup copy() {
        return new RenewalRollup(
                code,
                name,
                limit,
                active,
                capacity,
                discount,
                fiscalPeriod,
                locale,
                updatedAt,
                budget,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
