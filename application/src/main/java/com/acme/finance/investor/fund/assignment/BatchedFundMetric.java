package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.text.Text;

/** A batched fund metric as the fund team keeps it. */
public final class BatchedFundMetric {
    private String code;
    private String name;
    private String category;
    private final double interestRate;
    private final double budget;
    private final int limit;
    private final String glAccount;
    private final String reviewer;
    private BatchedFundMetricStatus status;

    public BatchedFundMetric(
            String code,
            String name,
            String category,
            double interestRate,
            double budget,
            int limit,
            String glAccount,
            String reviewer,
            BatchedFundMetricStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.interestRate = interestRate;
        this.budget = budget;
        this.limit = limit;
        this.glAccount = glAccount;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getBudget() {
        return budget;
    }

    public int getLimit() {
        return limit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public BatchedFundMetricStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedFundMetricStatus status) {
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

    public boolean canMoveTo(BatchedFundMetricStatus next) {
        switch (status) {
            case OPEN -> {
                return next == BatchedFundMetricStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == BatchedFundMetricStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedFundMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched fund metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netExposure() {
        return Math.round(((double) limit - interestRate) * 100.0) / 100.0;
    }

    public BatchedFundMetric copy() {
        return new BatchedFundMetric(code, name, category, interestRate, budget, limit, glAccount, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
