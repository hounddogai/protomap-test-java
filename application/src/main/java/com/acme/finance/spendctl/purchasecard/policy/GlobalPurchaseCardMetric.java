package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.text.Text;

/** A global purchase card metric. Its code is unique within a tenant. */
public final class GlobalPurchaseCardMetric {
    private String code;
    private String label;
    private final double interestRate;
    private final int durationMinutes;
    private final String ledgerCode;
    private int endsAt;
    private final double budget;
    private final double taxRate;
    private String country;
    private final double maximum;
    private GlobalPurchaseCardMetricStatus status;

    public GlobalPurchaseCardMetric(
            String code,
            String label,
            double interestRate,
            int durationMinutes,
            String ledgerCode,
            int endsAt,
            double budget,
            double taxRate,
            String country,
            double maximum,
            GlobalPurchaseCardMetricStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.durationMinutes = durationMinutes;
        this.ledgerCode = ledgerCode;
        this.endsAt = endsAt;
        this.budget = budget;
        this.taxRate = taxRate;
        this.country = country;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getBudget() {
        return budget;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getMaximum() {
        return maximum;
    }

    public GlobalPurchaseCardMetricStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPurchaseCardMetricStatus status) {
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

    public boolean canMoveTo(GlobalPurchaseCardMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalPurchaseCardMetricStatus.GRANTED || next == GlobalPurchaseCardMetricStatus.REVOKED;
            }
            case GRANTED -> {
                return next == GlobalPurchaseCardMetricStatus.REVOKED || next == GlobalPurchaseCardMetricStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalPurchaseCardMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global purchase card metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "global purchase card metric", code);
    }

    public double projectedValue() {
        return Math.round((budget - maximum) * 100.0) / 100.0;
    }

    public GlobalPurchaseCardMetric copy() {
        return new GlobalPurchaseCardMetric(
                code,
                label,
                interestRate,
                durationMinutes,
                ledgerCode,
                endsAt,
                budget,
                taxRate,
                country,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
