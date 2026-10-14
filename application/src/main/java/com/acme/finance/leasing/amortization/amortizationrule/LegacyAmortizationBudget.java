package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.text.Text;

/** The record of a legacy amortization budget and its current status. */
public final class LegacyAmortizationBudget {
    private final String code;
    private String title;
    private final String name;
    private int expiresAt;
    private double ratio;
    private LegacyAmortizationBudgetStatus status;

    public LegacyAmortizationBudget(
            String code,
            String title,
            String name,
            int expiresAt,
            double ratio,
            LegacyAmortizationBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.expiresAt = expiresAt;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public LegacyAmortizationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAmortizationBudgetStatus status) {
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

    public boolean canMoveTo(LegacyAmortizationBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LegacyAmortizationBudgetStatus.READY || next == LegacyAmortizationBudgetStatus.DRAINING;
            }
            case WARMING -> {
                return next == LegacyAmortizationBudgetStatus.STOPPED;
            }
            case READY -> {
                return next == LegacyAmortizationBudgetStatus.DRAINING || next == LegacyAmortizationBudgetStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyAmortizationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy amortization budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy amortization budget", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) expiresAt - ratio) * 100.0) / 100.0;
    }

    public LegacyAmortizationBudget copy() {
        return new LegacyAmortizationBudget(code, title, name, expiresAt, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
