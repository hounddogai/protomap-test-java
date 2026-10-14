package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.text.Text;

/** A capital call tier. Its code is unique within a tenant. */
public final class CapitalCallTier {
    private final String code;
    private final String title;
    private final double fxRate;
    private final String counterparty;
    private final String costCenter;
    private final double maximum;
    private final double score;
    private CapitalCallTierStatus status;

    public CapitalCallTier(
            String code,
            String title,
            double fxRate,
            String counterparty,
            String costCenter,
            double maximum,
            double score,
            CapitalCallTierStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.counterparty = counterparty;
        this.costCenter = costCenter;
        this.maximum = maximum;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getScore() {
        return score;
    }

    public CapitalCallTierStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallTierStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == CapitalCallTierStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == CapitalCallTierStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedValue() {
        return Math.round(maximum * score * 100.0) / 100.0;
    }

    public CapitalCallTier copy() {
        return new CapitalCallTier(code, title, fxRate, counterparty, costCenter, maximum, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
