package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.text.Text;

/** A cash position score. Its code is unique within a tenant. */
public final class CashPositionScore {
    private final String code;
    private final String label;
    private final double rate;
    private final String unit;
    private final double floorValue;
    private final String source;
    private final double fxRate;
    private final double principal;
    private final String phone;
    private final double ceiling;
    private final int tenorDays;
    private CashPositionScoreStatus status;

    public CashPositionScore(
            String code,
            String label,
            double rate,
            String unit,
            double floorValue,
            String source,
            double fxRate,
            double principal,
            String phone,
            double ceiling,
            int tenorDays,
            CashPositionScoreStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.unit = unit;
        this.floorValue = floorValue;
        this.source = source;
        this.fxRate = fxRate;
        this.principal = principal;
        this.phone = phone;
        this.ceiling = ceiling;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public String getUnit() {
        return unit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getSource() {
        return source;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getPhone() {
        return phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public CashPositionScoreStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CashPositionScoreStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CashPositionScoreStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round((fxRate + ceiling) * 100.0) / 100.0;
    }

    public CashPositionScore copy() {
        return new CashPositionScore(
                code,
                label,
                rate,
                unit,
                floorValue,
                source,
                fxRate,
                principal,
                phone,
                ceiling,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
