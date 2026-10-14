package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.text.Text;

/** One spend limit group, with what the planners need to act on it. */
public final class SpendLimitGroup {
    private final String code;
    private final String name;
    private final double interestRate;
    private final double score;
    private final int limit;
    private final String currency;
    private SpendLimitGroupStatus status;

    public SpendLimitGroup(
            String code,
            String name,
            double interestRate,
            double score,
            int limit,
            String currency,
            SpendLimitGroupStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.score = score;
        this.limit = limit;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getScore() {
        return score;
    }

    public int getLimit() {
        return limit;
    }

    public String getCurrency() {
        return currency;
    }

    public SpendLimitGroupStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitGroupStatus status) {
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

    public boolean canMoveTo(SpendLimitGroupStatus next) {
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
                return next == SpendLimitGroupStatus.RUNNING || next == SpendLimitGroupStatus.DONE;
            }
            case RUNNING -> {
                return next == SpendLimitGroupStatus.DONE || next == SpendLimitGroupStatus.FAILED;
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

    public void moveTo(SpendLimitGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round((score - interestRate) * 100.0) / 100.0;
    }

    public SpendLimitGroup copy() {
        return new SpendLimitGroup(code, name, interestRate, score, limit, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
