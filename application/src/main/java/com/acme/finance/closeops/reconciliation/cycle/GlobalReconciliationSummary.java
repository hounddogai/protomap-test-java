package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.text.Text;

/** A global reconciliation summary as the reconciliation team keeps it. */
public final class GlobalReconciliationSummary {
    private final String code;
    private final String title;
    private final String costCenter;
    private final double exposure;
    private final String unit;
    private final String segment;
    private final double ceiling;
    private GlobalReconciliationSummaryStatus status;

    public GlobalReconciliationSummary(
            String code,
            String title,
            String costCenter,
            double exposure,
            String unit,
            String segment,
            double ceiling,
            GlobalReconciliationSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.exposure = exposure;
        this.unit = unit;
        this.segment = segment;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getExposure() {
        return exposure;
    }

    public String getUnit() {
        return unit;
    }

    public String getSegment() {
        return segment;
    }

    public double getCeiling() {
        return ceiling;
    }

    public GlobalReconciliationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalReconciliationSummaryStatus status) {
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

    public boolean canMoveTo(GlobalReconciliationSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalReconciliationSummaryStatus.CLOSED;
            }
            case PENDING -> {
                return next == GlobalReconciliationSummaryStatus.ACTIVE || next == GlobalReconciliationSummaryStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == GlobalReconciliationSummaryStatus.SUSPENDED || next == GlobalReconciliationSummaryStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == GlobalReconciliationSummaryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(GlobalReconciliationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global reconciliation summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global reconciliation summary", code);
    }

    public double effectiveValue() {
        return Math.round((ceiling + exposure) * 100.0) / 100.0;
    }

    public GlobalReconciliationSummary copy() {
        return new GlobalReconciliationSummary(code, title, costCenter, exposure, unit, segment, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
