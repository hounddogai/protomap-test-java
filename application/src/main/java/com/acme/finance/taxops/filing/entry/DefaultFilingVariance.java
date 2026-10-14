package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.text.Text;

/** The record of a default filing variance and its current status. */
public final class DefaultFilingVariance {
    private final String code;
    private final String title;
    private final double exposure;
    private int updatedAt;
    private final double amount;
    private final String counterparty;
    private final String country;
    private final double score;
    private final double rate;
    private final String segment;
    private DefaultFilingVarianceStatus status;

    public DefaultFilingVariance(
            String code,
            String title,
            double exposure,
            int updatedAt,
            double amount,
            String counterparty,
            String country,
            double score,
            double rate,
            String segment,
            DefaultFilingVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.updatedAt = updatedAt;
        this.amount = amount;
        this.counterparty = counterparty;
        this.country = country;
        this.score = score;
        this.rate = rate;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getExposure() {
        return exposure;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getAmount() {
        return amount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCountry() {
        return country;
    }

    public double getScore() {
        return score;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public DefaultFilingVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultFilingVarianceStatus status) {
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

    public boolean canMoveTo(DefaultFilingVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DefaultFilingVarianceStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultFilingVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default filing variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "default filing variance", code);
    }

    public double weightedExposure() {
        return Math.round((exposure + amount) * 100.0) / 100.0;
    }

    public DefaultFilingVariance copy() {
        return new DefaultFilingVariance(
                code,
                title,
                exposure,
                updatedAt,
                amount,
                counterparty,
                country,
                score,
                rate,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
