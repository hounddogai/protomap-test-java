package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.text.Text;

/** The record of a performance obligation claim and its current status. */
public final class PerformanceObligationClaim {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private final String source;
    private final double rate;
    private final double taxRate;
    private final String glAccount;
    private final double fxRate;
    private PerformanceObligationClaimStatus status;

    public PerformanceObligationClaim(
            String code,
            String label,
            int durationMinutes,
            String source,
            double rate,
            double taxRate,
            String glAccount,
            double fxRate,
            PerformanceObligationClaimStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.source = source;
        this.rate = rate;
        this.taxRate = taxRate;
        this.glAccount = glAccount;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSource() {
        return source;
    }

    public double getRate() {
        return rate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public PerformanceObligationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationClaimStatus status) {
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

    public boolean canMoveTo(PerformanceObligationClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PerformanceObligationClaimStatus.COMPLETED || next == PerformanceObligationClaimStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == PerformanceObligationClaimStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "performance obligation claim", code);
    }

    public double projectedTotal() {
        return Math.round(((double) durationMinutes + rate) * 100.0) / 100.0;
    }

    public PerformanceObligationClaim copy() {
        return new PerformanceObligationClaim(
                code,
                label,
                durationMinutes,
                source,
                rate,
                taxRate,
                glAccount,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
