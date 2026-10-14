package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a performance obligation target and its current status. */
public final class PerformanceObligationTarget {
    private String code;
    private String name;
    private String invoiceRef;
    private final String source;
    private final double ceiling;
    private final String label;
    private int revision;
    private final String description;
    private final int limit;
    private PerformanceObligationTargetStatus status;

    public PerformanceObligationTarget(
            String code,
            String name,
            String invoiceRef,
            String source,
            double ceiling,
            String label,
            int revision,
            String description,
            int limit,
            PerformanceObligationTargetStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.source = source;
        this.ceiling = ceiling;
        this.label = label;
        this.revision = revision;
        this.description = description;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getSource() {
        return source;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getDescription() {
        return description;
    }

    public int getLimit() {
        return limit;
    }

    public PerformanceObligationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationTargetStatus status) {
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

    public boolean canMoveTo(PerformanceObligationTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PerformanceObligationTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "performance obligation target", code);
    }

    public double adjustedExposure() {
        return Math.round((ceiling + (double) limit) * 100.0) / 100.0;
    }

    public PerformanceObligationTarget copy() {
        return new PerformanceObligationTarget(
                code,
                name,
                invoiceRef,
                source,
                ceiling,
                label,
                revision,
                description,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
