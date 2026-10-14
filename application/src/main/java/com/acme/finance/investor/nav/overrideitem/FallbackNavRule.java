package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.text.Text;

/** A fallback nav rule as the nav team keeps it. */
public final class FallbackNavRule {
    private final String code;
    private final String label;
    private String fiscalPeriod;
    private int startsAt;
    private int windowDays;
    private double interestRate;
    private final String invoiceRef;
    private final double minimum;
    private final String summary;
    private FallbackNavRuleStatus status;

    public FallbackNavRule(
            String code,
            String label,
            String fiscalPeriod,
            int startsAt,
            int windowDays,
            double interestRate,
            String invoiceRef,
            double minimum,
            String summary,
            FallbackNavRuleStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.startsAt = startsAt;
        this.windowDays = windowDays;
        this.interestRate = interestRate;
        this.invoiceRef = invoiceRef;
        this.minimum = minimum;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getSummary() {
        return summary;
    }

    public FallbackNavRuleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackNavRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackNavRuleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FallbackNavRuleStatus.ACTIVE || next == FallbackNavRuleStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == FallbackNavRuleStatus.SUSPENDED || next == FallbackNavRuleStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == FallbackNavRuleStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackNavRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback nav rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback nav rule", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) startsAt - minimum) * 100.0) / 100.0;
    }

    public FallbackNavRule copy() {
        return new FallbackNavRule(
                code,
                label,
                fiscalPeriod,
                startsAt,
                windowDays,
                interestRate,
                invoiceRef,
                minimum,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
