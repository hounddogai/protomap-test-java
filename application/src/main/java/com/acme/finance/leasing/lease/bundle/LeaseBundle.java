package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a lease bundle and its current status. */
public final class LeaseBundle {
    private final String code;
    private final String name;
    private final String reviewer;
    private final double margin;
    private final double weight;
    private final String locale;
    private final String currency;
    private final String glAccount;
    private final String unit;
    private final int retries;
    private LeaseBundleStatus status;

    public LeaseBundle(
            String code,
            String name,
            String reviewer,
            double margin,
            double weight,
            String locale,
            String currency,
            String glAccount,
            String unit,
            int retries,
            LeaseBundleStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.margin = margin;
        this.weight = weight;
        this.locale = locale;
        this.currency = currency;
        this.glAccount = glAccount;
        this.unit = unit;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public double getWeight() {
        return weight;
    }

    public String getLocale() {
        return locale;
    }

    public String getCurrency() {
        return currency;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getUnit() {
        return unit;
    }

    public int getRetries() {
        return retries;
    }

    public LeaseBundleStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseBundleStatus status) {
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

    public boolean canMoveTo(LeaseBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LeaseBundleStatus.VALIDATED || next == LeaseBundleStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LeaseBundleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LeaseBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lease bundle", code);
    }

    public double netExposure() {
        return Math.round((double) retries * weight * 100.0) / 100.0;
    }

    public LeaseBundle copy() {
        return new LeaseBundle(
                code,
                name,
                reviewer,
                margin,
                weight,
                locale,
                currency,
                glAccount,
                unit,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
