package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;

/** A credit line metric. Its code is unique within a tenant. */
public final class CreditLineMetric {
    private String code;
    private final String label;
    private String ledgerCode;
    private int endsAt;
    private final double fxRate;
    private double budget;
    private CreditLineMetricStatus status;

    public CreditLineMetric(
            String code,
            String label,
            String ledgerCode,
            int endsAt,
            double fxRate,
            double budget,
            CreditLineMetricStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.budget = budget;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public CreditLineMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineMetricStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CreditLineMetricStatus.WARMING || next == CreditLineMetricStatus.STOPPED;
            }
            case WARMING -> {
                return next == CreditLineMetricStatus.DRAINING || next == CreditLineMetricStatus.STOPPED;
            }
            case READY -> {
                return next == CreditLineMetricStatus.DRAINING || next == CreditLineMetricStatus.STOPPED;
            }
            case DRAINING -> {
                return next == CreditLineMetricStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "credit line metric", code);
    }

    public double netVolume() {
        return Math.round(((double) endsAt - budget) * 100.0) / 100.0;
    }

    public CreditLineMetric copy() {
        return new CreditLineMetric(code, label, ledgerCode, endsAt, fxRate, budget, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
