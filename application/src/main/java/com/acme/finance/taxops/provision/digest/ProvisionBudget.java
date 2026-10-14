package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.text.Text;

/** A provision budget. Its code is unique within a tenant. */
public final class ProvisionBudget {
    private final String code;
    private String name;
    private final String phone;
    private final double fxRate;
    private int createdAt;
    private String country;
    private final int startsAt;
    private final int limit;
    private final double threshold;
    private final String region;
    private final String summary;
    private ProvisionBudgetStatus status;

    public ProvisionBudget(
            String code,
            String name,
            String phone,
            double fxRate,
            int createdAt,
            String country,
            int startsAt,
            int limit,
            double threshold,
            String region,
            String summary,
            ProvisionBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.fxRate = fxRate;
        this.createdAt = createdAt;
        this.country = country;
        this.startsAt = startsAt;
        this.limit = limit;
        this.threshold = threshold;
        this.region = region;
        this.summary = summary;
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

    public String getPhone() {
        return phone;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getLimit() {
        return limit;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getRegion() {
        return region;
    }

    public String getSummary() {
        return summary;
    }

    public ProvisionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionBudgetStatus status) {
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

    public boolean canMoveTo(ProvisionBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ProvisionBudgetStatus.RESOLVED || next == ProvisionBudgetStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == ProvisionBudgetStatus.REOPENED || next == ProvisionBudgetStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ProvisionBudgetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round((threshold - (double) startsAt) * 100.0) / 100.0;
    }

    public ProvisionBudget copy() {
        return new ProvisionBudget(
                code,
                name,
                phone,
                fxRate,
                createdAt,
                country,
                startsAt,
                limit,
                threshold,
                region,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
