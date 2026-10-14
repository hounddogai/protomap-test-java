package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.text.Text;

/** One fallback performance obligation group, with what the planners need to act on it. */
public final class FallbackPerformanceObligationGroup {
    private final String code;
    private final String title;
    private final String description;
    private final String unit;
    private final String invoiceRef;
    private final int quantity;
    private FallbackPerformanceObligationGroupStatus status;

    public FallbackPerformanceObligationGroup(
            String code,
            String title,
            String description,
            String unit,
            String invoiceRef,
            int quantity,
            FallbackPerformanceObligationGroupStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.unit = unit;
        this.invoiceRef = invoiceRef;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getUnit() {
        return unit;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getQuantity() {
        return quantity;
    }

    public FallbackPerformanceObligationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPerformanceObligationGroupStatus status) {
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

    public boolean canMoveTo(FallbackPerformanceObligationGroupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FallbackPerformanceObligationGroupStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == FallbackPerformanceObligationGroupStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == FallbackPerformanceObligationGroupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackPerformanceObligationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback performance obligation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public FallbackPerformanceObligationGroup copy() {
        return new FallbackPerformanceObligationGroup(code, title, description, unit, invoiceRef, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
