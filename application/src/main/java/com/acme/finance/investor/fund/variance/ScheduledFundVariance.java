package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.text.Text;

/** A scheduled fund variance as the fund team keeps it. */
public final class ScheduledFundVariance {
    private final String code;
    private final String title;
    private final double amount;
    private final double interestRate;
    private final String category;
    private final String region;
    private final String ownerId;
    private final String description;
    private final double fxRate;
    private ScheduledFundVarianceStatus status;

    public ScheduledFundVariance(
            String code,
            String title,
            double amount,
            double interestRate,
            String category,
            String region,
            String ownerId,
            String description,
            double fxRate,
            ScheduledFundVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.interestRate = interestRate;
        this.category = category;
        this.region = region;
        this.ownerId = ownerId;
        this.description = description;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCategory() {
        return category;
    }

    public String getRegion() {
        return region;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getDescription() {
        return description;
    }

    public double getFxRate() {
        return fxRate;
    }

    public ScheduledFundVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledFundVarianceStatus status) {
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

    public boolean canMoveTo(ScheduledFundVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledFundVarianceStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ScheduledFundVarianceStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledFundVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled fund variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round(interestRate * amount * 100.0) / 100.0;
    }

    public ScheduledFundVariance copy() {
        return new ScheduledFundVariance(
                code,
                title,
                amount,
                interestRate,
                category,
                region,
                ownerId,
                description,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
