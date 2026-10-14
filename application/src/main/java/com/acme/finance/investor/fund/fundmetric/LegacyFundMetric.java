package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.text.Text;

/** The record of a legacy fund metric and its current status. */
public final class LegacyFundMetric {
    private String code;
    private final String title;
    private final double maximum;
    private String counterparty;
    private double fxRate;
    private final String reviewer;
    private int capacity;
    private int quantity;
    private int startsAt;
    private final boolean approved;
    private final double taxRate;
    private LegacyFundMetricStatus status;

    public LegacyFundMetric(
            String code,
            String title,
            double maximum,
            String counterparty,
            double fxRate,
            String reviewer,
            int capacity,
            int quantity,
            int startsAt,
            boolean approved,
            double taxRate,
            LegacyFundMetricStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.counterparty = counterparty;
        this.fxRate = fxRate;
        this.reviewer = reviewer;
        this.capacity = capacity;
        this.quantity = quantity;
        this.startsAt = startsAt;
        this.approved = approved;
        this.taxRate = taxRate;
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

    public double getMaximum() {
        return maximum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public LegacyFundMetricStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyFundMetricStatus status) {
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

    public boolean canMoveTo(LegacyFundMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LegacyFundMetricStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LegacyFundMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy fund metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) capacity - (double) quantity) * 100.0) / 100.0;
    }

    public LegacyFundMetric copy() {
        return new LegacyFundMetric(
                code,
                title,
                maximum,
                counterparty,
                fxRate,
                reviewer,
                capacity,
                quantity,
                startsAt,
                approved,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
