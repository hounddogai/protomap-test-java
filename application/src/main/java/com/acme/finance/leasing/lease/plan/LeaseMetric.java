package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;

/** The record of a lease metric and its current status. */
public final class LeaseMetric {
    private String code;
    private final String title;
    private final double discount;
    private String counterparty;
    private double amount;
    private double threshold;
    private final double score;
    private LeaseMetricStatus status;

    public LeaseMetric(
            String code,
            String title,
            double discount,
            String counterparty,
            double amount,
            double threshold,
            double score,
            LeaseMetricStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.counterparty = counterparty;
        this.amount = amount;
        this.threshold = threshold;
        this.score = score;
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

    public double getDiscount() {
        return discount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getScore() {
        return score;
    }

    public LeaseMetricStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseMetricStatus status) {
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

    public boolean canMoveTo(LeaseMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == LeaseMetricStatus.SUSPENDED || next == LeaseMetricStatus.CLOSED;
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

    public void moveTo(LeaseMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lease metric", code);
    }

    public double adjustedLoad() {
        return Math.round((discount + score) * 100.0) / 100.0;
    }

    public LeaseMetric copy() {
        return new LeaseMetric(code, title, discount, counterparty, amount, threshold, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
