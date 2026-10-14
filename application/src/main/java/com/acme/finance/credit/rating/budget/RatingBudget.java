package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.text.Text;

/** One rating budget, with what the planners need to act on it. */
public final class RatingBudget {
    private String code;
    private final String title;
    private int expiresAt;
    private final double interestRate;
    private double fxRate;
    private final String region;
    private final String description;
    private final String name;
    private final String contactEmail;
    private final double minimum;
    private RatingBudgetStatus status;

    public RatingBudget(
            String code,
            String title,
            int expiresAt,
            double interestRate,
            double fxRate,
            String region,
            String description,
            String name,
            String contactEmail,
            double minimum,
            RatingBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.interestRate = interestRate;
        this.fxRate = fxRate;
        this.region = region;
        this.description = description;
        this.name = name;
        this.contactEmail = contactEmail;
        this.minimum = minimum;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getRegion() {
        return region;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getMinimum() {
        return minimum;
    }

    public RatingBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(RatingBudgetStatus status) {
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

    public boolean canMoveTo(RatingBudgetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == RatingBudgetStatus.RUNNING || next == RatingBudgetStatus.DONE;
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

    public void moveTo(RatingBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedExposure() {
        return Math.round((interestRate + minimum) * 100.0) / 100.0;
    }

    public RatingBudget copy() {
        return new RatingBudget(
                code,
                title,
                expiresAt,
                interestRate,
                fxRate,
                region,
                description,
                name,
                contactEmail,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
