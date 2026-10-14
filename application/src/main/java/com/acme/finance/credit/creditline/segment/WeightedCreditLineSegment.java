package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.text.Text;

/** One weighted credit line segment, with what the planners need to act on it. */
public final class WeightedCreditLineSegment {
    private String code;
    private final String title;
    private final double minimum;
    private int expiresAt;
    private String country;
    private final double amount;
    private final int updatedAt;
    private String fiscalPeriod;
    private final String unit;
    private WeightedCreditLineSegmentStatus status;

    public WeightedCreditLineSegment(
            String code,
            String title,
            double minimum,
            int expiresAt,
            String country,
            double amount,
            int updatedAt,
            String fiscalPeriod,
            String unit,
            WeightedCreditLineSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.expiresAt = expiresAt;
        this.country = country;
        this.amount = amount;
        this.updatedAt = updatedAt;
        this.fiscalPeriod = fiscalPeriod;
        this.unit = unit;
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

    public double getMinimum() {
        return minimum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getAmount() {
        return amount;
    }

    public int getUpdatedAt() {
        return updatedAt;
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

    public WeightedCreditLineSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCreditLineSegmentStatus status) {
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

    public boolean canMoveTo(WeightedCreditLineSegmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == WeightedCreditLineSegmentStatus.RUNNING || next == WeightedCreditLineSegmentStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(WeightedCreditLineSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted credit line segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(minimum * amount * 100.0) / 100.0;
    }

    public WeightedCreditLineSegment copy() {
        return new WeightedCreditLineSegment(
                code,
                title,
                minimum,
                expiresAt,
                country,
                amount,
                updatedAt,
                fiscalPeriod,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
