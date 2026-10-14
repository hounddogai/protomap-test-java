package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.text.Text;

/** A tiered pool budget. Its code is unique within a tenant. */
public final class TieredPoolBudget {
    private final String code;
    private final String title;
    private final double amount;
    private int durationMinutes;
    private final double score;
    private String region;
    private final String reviewer;
    private TieredPoolBudgetStatus status;

    public TieredPoolBudget(
            String code,
            String title,
            double amount,
            int durationMinutes,
            double score,
            String region,
            String reviewer,
            TieredPoolBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.durationMinutes = durationMinutes;
        this.score = score;
        this.region = region;
        this.reviewer = reviewer;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getScore() {
        return score;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getReviewer() {
        return reviewer;
    }

    public TieredPoolBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPoolBudgetStatus status) {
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

    public boolean canMoveTo(TieredPoolBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TieredPoolBudgetStatus.APPROVED || next == TieredPoolBudgetStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == TieredPoolBudgetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TieredPoolBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered pool budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered pool budget", code);
    }

    public double effectiveLoad() {
        return Math.round((score + amount) * 100.0) / 100.0;
    }

    public TieredPoolBudget copy() {
        return new TieredPoolBudget(code, title, amount, durationMinutes, score, region, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
