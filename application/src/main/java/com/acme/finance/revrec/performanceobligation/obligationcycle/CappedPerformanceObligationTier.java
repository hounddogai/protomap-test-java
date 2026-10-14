package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;

/** One capped performance obligation tier, with what the planners need to act on it. */
public final class CappedPerformanceObligationTier {
    private final String code;
    private final String label;
    private final double maximum;
    private final int valueDate;
    private final String summary;
    private int startsAt;
    private final String invoiceRef;
    private final double exposure;
    private final String contactEmail;
    private final double budget;
    private CappedPerformanceObligationTierStatus status;

    public CappedPerformanceObligationTier(
            String code,
            String label,
            double maximum,
            int valueDate,
            String summary,
            int startsAt,
            String invoiceRef,
            double exposure,
            String contactEmail,
            double budget,
            CappedPerformanceObligationTierStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.valueDate = valueDate;
        this.summary = summary;
        this.startsAt = startsAt;
        this.invoiceRef = invoiceRef;
        this.exposure = exposure;
        this.contactEmail = contactEmail;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getSummary() {
        return summary;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getExposure() {
        return exposure;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getBudget() {
        return budget;
    }

    public CappedPerformanceObligationTierStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPerformanceObligationTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedPerformanceObligationTierStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CappedPerformanceObligationTierStatus.RESOLVED || next == CappedPerformanceObligationTierStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == CappedPerformanceObligationTierStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CappedPerformanceObligationTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedPerformanceObligationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped performance obligation tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netTotal() {
        return Math.round(budget * (double) valueDate * 100.0) / 100.0;
    }

    public CappedPerformanceObligationTier copy() {
        return new CappedPerformanceObligationTier(
                code,
                label,
                maximum,
                valueDate,
                summary,
                startsAt,
                invoiceRef,
                exposure,
                contactEmail,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
