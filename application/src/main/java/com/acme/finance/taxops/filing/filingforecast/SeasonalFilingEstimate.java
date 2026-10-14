package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal filing estimate and its current status. */
public final class SeasonalFilingEstimate {
    private String code;
    private String title;
    private int endsAt;
    private final double discount;
    private final double principal;
    private double rate;
    private final double ceiling;
    private final double ratio;
    private SeasonalFilingEstimateStatus status;

    public SeasonalFilingEstimate(
            String code,
            String title,
            int endsAt,
            double discount,
            double principal,
            double rate,
            double ceiling,
            double ratio,
            SeasonalFilingEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.discount = discount;
        this.principal = principal;
        this.rate = rate;
        this.ceiling = ceiling;
        this.ratio = ratio;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getDiscount() {
        return discount;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getRatio() {
        return ratio;
    }

    public SeasonalFilingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalFilingEstimateStatus status) {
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

    public boolean canMoveTo(SeasonalFilingEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SeasonalFilingEstimateStatus.PENDING || next == SeasonalFilingEstimateStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == SeasonalFilingEstimateStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SeasonalFilingEstimateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalFilingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal filing estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedValue() {
        return Math.round(principal * rate * 100.0) / 100.0;
    }

    public SeasonalFilingEstimate copy() {
        return new SeasonalFilingEstimate(code, title, endsAt, discount, principal, rate, ceiling, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
