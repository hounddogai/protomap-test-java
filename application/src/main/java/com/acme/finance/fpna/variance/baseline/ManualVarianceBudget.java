package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a manual variance budget and its current status. */
public final class ManualVarianceBudget {
    private final String code;
    private final String label;
    private final String currency;
    private final String summary;
    private final double taxRate;
    private final String phone;
    private final double rate;
    private int updatedAt;
    private final int windowDays;
    private ManualVarianceBudgetStatus status;

    public ManualVarianceBudget(
            String code,
            String label,
            String currency,
            String summary,
            double taxRate,
            String phone,
            double rate,
            int updatedAt,
            int windowDays,
            ManualVarianceBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.summary = summary;
        this.taxRate = taxRate;
        this.phone = phone;
        this.rate = rate;
        this.updatedAt = updatedAt;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCurrency() {
        return currency;
    }

    public String getSummary() {
        return summary;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getPhone() {
        return phone;
    }

    public double getRate() {
        return rate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public ManualVarianceBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ManualVarianceBudgetStatus status) {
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

    public boolean canMoveTo(ManualVarianceBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ManualVarianceBudgetStatus.APPROVED || next == ManualVarianceBudgetStatus.REJECTED;
            }
            case APPROVED -> {
                return next == ManualVarianceBudgetStatus.REJECTED || next == ManualVarianceBudgetStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ManualVarianceBudgetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ManualVarianceBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual variance budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netVolume() {
        return Math.round(rate * (double) windowDays * 100.0) / 100.0;
    }

    public ManualVarianceBudget copy() {
        return new ManualVarianceBudget(
                code,
                label,
                currency,
                summary,
                taxRate,
                phone,
                rate,
                updatedAt,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
