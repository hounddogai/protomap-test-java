package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.text.Text;

/** A primary vendor spend rollup. Its code is unique within a tenant. */
public final class PrimaryVendorSpendRollup {
    private final String code;
    private final String label;
    private String reviewer;
    private double maximum;
    private final double budget;
    private String externalRef;
    private final String source;
    private PrimaryVendorSpendRollupStatus status;

    public PrimaryVendorSpendRollup(
            String code,
            String label,
            String reviewer,
            double maximum,
            double budget,
            String externalRef,
            String source,
            PrimaryVendorSpendRollupStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.maximum = maximum;
        this.budget = budget;
        this.externalRef = externalRef;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getBudget() {
        return budget;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getSource() {
        return source;
    }

    public PrimaryVendorSpendRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryVendorSpendRollupStatus status) {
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

    public boolean canMoveTo(PrimaryVendorSpendRollupStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PrimaryVendorSpendRollupStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryVendorSpendRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary vendor spend rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round((budget - maximum) * 100.0) / 100.0;
    }

    public PrimaryVendorSpendRollup copy() {
        return new PrimaryVendorSpendRollup(code, label, reviewer, maximum, budget, externalRef, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
