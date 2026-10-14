package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.text.Text;

/** A withholding batch. Its code is unique within a tenant. */
public final class WithholdingBatch {
    private final String code;
    private String label;
    private final double margin;
    private final double budget;
    private final String country;
    private String invoiceRef;
    private int revision;
    private WithholdingBatchStatus status;

    public WithholdingBatch(
            String code,
            String label,
            double margin,
            double budget,
            String country,
            String invoiceRef,
            int revision,
            WithholdingBatchStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.budget = budget;
        this.country = country;
        this.invoiceRef = invoiceRef;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMargin() {
        return margin;
    }

    public double getBudget() {
        return budget;
    }

    public String getCountry() {
        return country;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public WithholdingBatchStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingBatchStatus status) {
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

    public boolean canMoveTo(WithholdingBatchStatus next) {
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
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(WithholdingBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "withholding batch", code);
    }

    public double effectiveExposure() {
        return Math.round((margin - budget) * 100.0) / 100.0;
    }

    public WithholdingBatch copy() {
        return new WithholdingBatch(code, label, margin, budget, country, invoiceRef, revision, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
