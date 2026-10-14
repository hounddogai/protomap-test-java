package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.text.Text;

/** A strict allocation rule. Its code is unique within a tenant. */
public final class StrictAllocationRule {
    private final String code;
    private final String name;
    private final double interestRate;
    private final String costCenter;
    private final int limit;
    private final int durationMinutes;
    private final int bookingDate;
    private final boolean archived;
    private final String currency;
    private final double ceiling;
    private StrictAllocationRuleStatus status;

    public StrictAllocationRule(
            String code,
            String name,
            double interestRate,
            String costCenter,
            int limit,
            int durationMinutes,
            int bookingDate,
            boolean archived,
            String currency,
            double ceiling,
            StrictAllocationRuleStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.costCenter = costCenter;
        this.limit = limit;
        this.durationMinutes = durationMinutes;
        this.bookingDate = bookingDate;
        this.archived = archived;
        this.currency = currency;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getLimit() {
        return limit;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCurrency() {
        return currency;
    }

    public double getCeiling() {
        return ceiling;
    }

    public StrictAllocationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAllocationRuleStatus status) {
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

    public boolean canMoveTo(StrictAllocationRuleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictAllocationRuleStatus.READY || next == StrictAllocationRuleStatus.STOPPED;
            }
            case WARMING -> {
                return next == StrictAllocationRuleStatus.READY || next == StrictAllocationRuleStatus.DRAINING;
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
                return next == StrictAllocationRuleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictAllocationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict allocation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netLoad() {
        return Math.round(interestRate * (double) limit * 100.0) / 100.0;
    }

    public StrictAllocationRule copy() {
        return new StrictAllocationRule(
                code,
                name,
                interestRate,
                costCenter,
                limit,
                durationMinutes,
                bookingDate,
                archived,
                currency,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
