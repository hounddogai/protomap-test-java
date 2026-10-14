package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.text.Text;

/** A primary distribution target. Its code is unique within a tenant. */
public final class PrimaryDistributionTarget {
    private final String code;
    private final String label;
    private int createdAt;
    private final String unit;
    private final boolean active;
    private final String counterparty;
    private final double margin;
    private final String source;
    private final String invoiceRef;
    private PrimaryDistributionTargetStatus status;

    public PrimaryDistributionTarget(
            String code,
            String label,
            int createdAt,
            String unit,
            boolean active,
            String counterparty,
            double margin,
            String source,
            String invoiceRef,
            PrimaryDistributionTargetStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.unit = unit;
        this.active = active;
        this.counterparty = counterparty;
        this.margin = margin;
        this.source = source;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isActive() {
        return active;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getMargin() {
        return margin;
    }

    public String getSource() {
        return source;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public PrimaryDistributionTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryDistributionTargetStatus status) {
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

    public boolean canMoveTo(PrimaryDistributionTargetStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PrimaryDistributionTargetStatus.READY || next == PrimaryDistributionTargetStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PrimaryDistributionTargetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryDistributionTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary distribution target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "primary distribution target", code);
    }

    public double adjustedValue() {
        return Math.round((double) createdAt * margin * 100.0) / 100.0;
    }

    public PrimaryDistributionTarget copy() {
        return new PrimaryDistributionTarget(
                code,
                label,
                createdAt,
                unit,
                active,
                counterparty,
                margin,
                source,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
