package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;

/** A rolling accrual claim as the accrual team keeps it. */
public final class RollingAccrualClaim {
    private String code;
    private String name;
    private String segment;
    private final String country;
    private int createdAt;
    private final int attempts;
    private final int valueDate;
    private final String unit;
    private final double fxRate;
    private RollingAccrualClaimStatus status;

    public RollingAccrualClaim(
            String code,
            String name,
            String segment,
            String country,
            int createdAt,
            int attempts,
            int valueDate,
            String unit,
            double fxRate,
            RollingAccrualClaimStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.country = country;
        this.createdAt = createdAt;
        this.attempts = attempts;
        this.valueDate = valueDate;
        this.unit = unit;
        this.fxRate = fxRate;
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

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getCountry() {
        return country;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getUnit() {
        return unit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public RollingAccrualClaimStatus getStatus() {
        return status;
    }

    public void setStatus(RollingAccrualClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingAccrualClaimStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RollingAccrualClaimStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == RollingAccrualClaimStatus.PUBLISHED || next == RollingAccrualClaimStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RollingAccrualClaimStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingAccrualClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling accrual claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling accrual claim", code);
    }

    public double netValue() {
        return Math.round(((double) createdAt + (double) attempts) * 100.0) / 100.0;
    }

    public RollingAccrualClaim copy() {
        return new RollingAccrualClaim(
                code,
                name,
                segment,
                country,
                createdAt,
                attempts,
                valueDate,
                unit,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
