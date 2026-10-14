package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.text.Text;

/** One rolling standalone price review, with what the planners need to act on it. */
public final class RollingStandalonePriceReview {
    private final String code;
    private final String name;
    private String fiscalPeriod;
    private String unit;
    private int version;
    private double rate;
    private final int quantity;
    private final String title;
    private double interestRate;
    private RollingStandalonePriceReviewStatus status;

    public RollingStandalonePriceReview(
            String code,
            String name,
            String fiscalPeriod,
            String unit,
            int version,
            double rate,
            int quantity,
            String title,
            double interestRate,
            RollingStandalonePriceReviewStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.unit = unit;
        this.version = version;
        this.rate = rate;
        this.quantity = quantity;
        this.title = title;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public RollingStandalonePriceReviewStatus getStatus() {
        return status;
    }

    public void setStatus(RollingStandalonePriceReviewStatus status) {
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

    public boolean canMoveTo(RollingStandalonePriceReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingStandalonePriceReviewStatus.WITHDRAWN;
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
                return next == RollingStandalonePriceReviewStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingStandalonePriceReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling standalone price review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) version - interestRate) * 100.0) / 100.0;
    }

    public RollingStandalonePriceReview copy() {
        return new RollingStandalonePriceReview(
                code,
                name,
                fiscalPeriod,
                unit,
                version,
                rate,
                quantity,
                title,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
