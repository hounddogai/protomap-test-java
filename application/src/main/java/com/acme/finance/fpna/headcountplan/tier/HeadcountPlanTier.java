package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.text.Text;

/** One headcount plan tier, with what the planners need to act on it. */
public final class HeadcountPlanTier {
    private String code;
    private final String title;
    private final double rate;
    private final String ownerId;
    private String name;
    private final double amount;
    private final double minimum;
    private int windowDays;
    private final double budget;
    private final String reviewer;
    private final String ledgerCode;
    private HeadcountPlanTierStatus status;

    public HeadcountPlanTier(
            String code,
            String title,
            double rate,
            String ownerId,
            String name,
            double amount,
            double minimum,
            int windowDays,
            double budget,
            String reviewer,
            String ledgerCode,
            HeadcountPlanTierStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.ownerId = ownerId;
        this.name = name;
        this.amount = amount;
        this.minimum = minimum;
        this.windowDays = windowDays;
        this.budget = budget;
        this.reviewer = reviewer;
        this.ledgerCode = ledgerCode;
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

    public double getRate() {
        return rate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAmount() {
        return amount;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getBudget() {
        return budget;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public HeadcountPlanTierStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanTierStatus status) {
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

    public boolean canMoveTo(HeadcountPlanTierStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == HeadcountPlanTierStatus.RUNNING || next == HeadcountPlanTierStatus.DONE;
            }
            case RUNNING -> {
                return next == HeadcountPlanTierStatus.DONE || next == HeadcountPlanTierStatus.FAILED;
            }
            case DONE -> {
                return next == HeadcountPlanTierStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveVolume() {
        return Math.round(amount * budget * 100.0) / 100.0;
    }

    public HeadcountPlanTier copy() {
        return new HeadcountPlanTier(
                code,
                title,
                rate,
                ownerId,
                name,
                amount,
                minimum,
                windowDays,
                budget,
                reviewer,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
