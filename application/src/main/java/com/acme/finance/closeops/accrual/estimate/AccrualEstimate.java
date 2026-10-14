package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.text.Text;

/** A accrual estimate. Its code is unique within a tenant. */
public final class AccrualEstimate {
    private final String code;
    private final String title;
    private final String timezone;
    private final double discount;
    private final String unit;
    private final String reviewer;
    private final double cost;
    private final String country;
    private final String name;
    private AccrualEstimateStatus status;

    public AccrualEstimate(
            String code,
            String title,
            String timezone,
            double discount,
            String unit,
            String reviewer,
            double cost,
            String country,
            String name,
            AccrualEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.discount = discount;
        this.unit = unit;
        this.reviewer = reviewer;
        this.cost = cost;
        this.country = country;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getDiscount() {
        return discount;
    }

    public String getUnit() {
        return unit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getCost() {
        return cost;
    }

    public String getCountry() {
        return country;
    }

    public String getName() {
        return name;
    }

    public AccrualEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualEstimateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AccrualEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "accrual estimate", code);
    }

    public double weightedExposure() {
        return Math.round((cost - discount) * 100.0) / 100.0;
    }

    public AccrualEstimate copy() {
        return new AccrualEstimate(code, title, timezone, discount, unit, reviewer, cost, country, name, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
