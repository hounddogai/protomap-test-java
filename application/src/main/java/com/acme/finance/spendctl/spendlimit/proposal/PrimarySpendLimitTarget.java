package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;

/** A primary spend limit target as the spend limit team keeps it. */
public final class PrimarySpendLimitTarget {
    private final String code;
    private final String title;
    private final double budget;
    private final boolean visible;
    private final String country;
    private final double interestRate;
    private PrimarySpendLimitTargetStatus status;

    public PrimarySpendLimitTarget(
            String code,
            String title,
            double budget,
            boolean visible,
            String country,
            double interestRate,
            PrimarySpendLimitTargetStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.visible = visible;
        this.country = country;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCountry() {
        return country;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public PrimarySpendLimitTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PrimarySpendLimitTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimarySpendLimitTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PrimarySpendLimitTargetStatus.SUSPENDED || next == PrimarySpendLimitTargetStatus.CLOSED;
            }
            case PENDING -> {
                return next == PrimarySpendLimitTargetStatus.ACTIVE || next == PrimarySpendLimitTargetStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimarySpendLimitTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary spend limit target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round((budget + interestRate) * 100.0) / 100.0;
    }

    public PrimarySpendLimitTarget copy() {
        return new PrimarySpendLimitTarget(code, title, budget, visible, country, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
