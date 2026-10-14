package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.text.Text;

/** A fund variance. Its code is unique within a tenant. */
public final class FundVariance {
    private final String code;
    private final String name;
    private final double taxRate;
    private String currency;
    private final int retries;
    private String reviewer;
    private final double rate;
    private final int batchSize;
    private final double margin;
    private final double cost;
    private final boolean active;
    private FundVarianceStatus status;

    public FundVariance(
            String code,
            String name,
            double taxRate,
            String currency,
            int retries,
            String reviewer,
            double rate,
            int batchSize,
            double margin,
            double cost,
            boolean active,
            FundVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.currency = currency;
        this.retries = retries;
        this.reviewer = reviewer;
        this.rate = rate;
        this.batchSize = batchSize;
        this.margin = margin;
        this.cost = cost;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getRetries() {
        return retries;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getRate() {
        return rate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getMargin() {
        return margin;
    }

    public double getCost() {
        return cost;
    }

    public boolean isActive() {
        return active;
    }

    public FundVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(FundVarianceStatus status) {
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

    public boolean canMoveTo(FundVarianceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FundVarianceStatus.DONE || next == FundVarianceStatus.FAILED;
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

    public void moveTo(FundVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fund variance", code);
    }

    public double netTotal() {
        return Math.round((margin - (double) batchSize) * 100.0) / 100.0;
    }

    public FundVariance copy() {
        return new FundVariance(
                code,
                name,
                taxRate,
                currency,
                retries,
                reviewer,
                rate,
                batchSize,
                margin,
                cost,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
