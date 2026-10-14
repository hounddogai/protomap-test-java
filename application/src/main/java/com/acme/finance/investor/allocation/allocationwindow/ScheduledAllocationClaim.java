package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled allocation claim and its current status. */
public final class ScheduledAllocationClaim {
    private final String code;
    private final String title;
    private final String source;
    private final double discount;
    private final String ledgerCode;
    private final String notes;
    private final String phone;
    private final String timezone;
    private final int capacity;
    private final double maximum;
    private final String counterparty;
    private ScheduledAllocationClaimStatus status;

    public ScheduledAllocationClaim(
            String code,
            String title,
            String source,
            double discount,
            String ledgerCode,
            String notes,
            String phone,
            String timezone,
            int capacity,
            double maximum,
            String counterparty,
            ScheduledAllocationClaimStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.discount = discount;
        this.ledgerCode = ledgerCode;
        this.notes = notes;
        this.phone = phone;
        this.timezone = timezone;
        this.capacity = capacity;
        this.maximum = maximum;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSource() {
        return source;
    }

    public double getDiscount() {
        return discount;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getNotes() {
        return notes;
    }

    public String getPhone() {
        return phone;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public ScheduledAllocationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledAllocationClaimStatus status) {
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

    public boolean canMoveTo(ScheduledAllocationClaimStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledAllocationClaimStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledAllocationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled allocation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled allocation claim", code);
    }

    public double weightedValue() {
        return Math.round((maximum + discount) * 100.0) / 100.0;
    }

    public ScheduledAllocationClaim copy() {
        return new ScheduledAllocationClaim(
                code,
                title,
                source,
                discount,
                ledgerCode,
                notes,
                phone,
                timezone,
                capacity,
                maximum,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
