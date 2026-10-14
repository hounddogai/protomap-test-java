package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.text.Text;

/** A adaptive bank statement claim as the bank statement team keeps it. */
public final class AdaptiveBankStatementClaim {
    private final String code;
    private final String title;
    private final double taxRate;
    private final boolean approved;
    private final String label;
    private final double floorValue;
    private final int capacity;
    private final String counterparty;
    private final int graceDays;
    private AdaptiveBankStatementClaimStatus status;

    public AdaptiveBankStatementClaim(
            String code,
            String title,
            double taxRate,
            boolean approved,
            String label,
            double floorValue,
            int capacity,
            String counterparty,
            int graceDays,
            AdaptiveBankStatementClaimStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.approved = approved;
        this.label = label;
        this.floorValue = floorValue;
        this.capacity = capacity;
        this.counterparty = counterparty;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public AdaptiveBankStatementClaimStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveBankStatementClaimStatus status) {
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

    public boolean canMoveTo(AdaptiveBankStatementClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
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
                return next == AdaptiveBankStatementClaimStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveBankStatementClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive bank statement claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveValue() {
        return Math.round((taxRate + floorValue) * 100.0) / 100.0;
    }

    public AdaptiveBankStatementClaim copy() {
        return new AdaptiveBankStatementClaim(
                code,
                title,
                taxRate,
                approved,
                label,
                floorValue,
                capacity,
                counterparty,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
