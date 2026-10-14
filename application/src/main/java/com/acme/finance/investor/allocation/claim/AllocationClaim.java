package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.text.Text;

/** The record of a allocation claim and its current status. */
public final class AllocationClaim {
    private String code;
    private String label;
    private final String summary;
    private String invoiceRef;
    private final String country;
    private final double rate;
    private final String unit;
    private final boolean visible;
    private double budget;
    private final boolean active;
    private AllocationClaimStatus status;

    public AllocationClaim(
            String code,
            String label,
            String summary,
            String invoiceRef,
            String country,
            double rate,
            String unit,
            boolean visible,
            double budget,
            boolean active,
            AllocationClaimStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.invoiceRef = invoiceRef;
        this.country = country;
        this.rate = rate;
        this.unit = unit;
        this.visible = visible;
        this.budget = budget;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSummary() {
        return summary;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getCountry() {
        return country;
    }

    public double getRate() {
        return rate;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public boolean isActive() {
        return active;
    }

    public AllocationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationClaimStatus status) {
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

    public boolean canMoveTo(AllocationClaimStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AllocationClaimStatus.DRAINING || next == AllocationClaimStatus.STOPPED;
            }
            case WARMING -> {
                return next == AllocationClaimStatus.READY || next == AllocationClaimStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == AllocationClaimStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AllocationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "allocation claim", code);
    }

    public double netValue() {
        return Math.round((rate + budget) * 100.0) / 100.0;
    }

    public AllocationClaim copy() {
        return new AllocationClaim(
                code,
                label,
                summary,
                invoiceRef,
                country,
                rate,
                unit,
                visible,
                budget,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
