package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.text.Text;

/** The record of a cash position agreement and its current status. */
public final class CashPositionAgreement {
    private final String code;
    private final String title;
    private final int retries;
    private final double fxRate;
    private final double weight;
    private final String timezone;
    private final int graceDays;
    private final double exposure;
    private final int durationMinutes;
    private final double cost;
    private int updatedAt;
    private CashPositionAgreementStatus status;

    public CashPositionAgreement(
            String code,
            String title,
            int retries,
            double fxRate,
            double weight,
            String timezone,
            int graceDays,
            double exposure,
            int durationMinutes,
            double cost,
            int updatedAt,
            CashPositionAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.fxRate = fxRate;
        this.weight = weight;
        this.timezone = timezone;
        this.graceDays = graceDays;
        this.exposure = exposure;
        this.durationMinutes = durationMinutes;
        this.cost = cost;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getWeight() {
        return weight;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getExposure() {
        return exposure;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getCost() {
        return cost;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public CashPositionAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionAgreementStatus status) {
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

    public boolean canMoveTo(CashPositionAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CashPositionAgreementStatus.REJECTED;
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
                return next == CashPositionAgreementStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CashPositionAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "cash position agreement", code);
    }

    public double effectiveTotal() {
        return Math.round((weight + (double) graceDays) * 100.0) / 100.0;
    }

    public CashPositionAgreement copy() {
        return new CashPositionAgreement(
                code,
                title,
                retries,
                fxRate,
                weight,
                timezone,
                graceDays,
                exposure,
                durationMinutes,
                cost,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
