package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;

/** One allocation milestone, with what the planners need to act on it. */
public final class AllocationMilestone {
    private String code;
    private final String label;
    private String ledgerCode;
    private final String counterparty;
    private int startsAt;
    private final double interestRate;
    private final int valueDate;
    private final String checksum;
    private final int bookingDate;
    private final int priority;
    private AllocationMilestoneStatus status;

    public AllocationMilestone(
            String code,
            String label,
            String ledgerCode,
            String counterparty,
            int startsAt,
            double interestRate,
            int valueDate,
            String checksum,
            int bookingDate,
            int priority,
            AllocationMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.counterparty = counterparty;
        this.startsAt = startsAt;
        this.interestRate = interestRate;
        this.valueDate = valueDate;
        this.checksum = checksum;
        this.bookingDate = bookingDate;
        this.priority = priority;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getPriority() {
        return priority;
    }

    public AllocationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AllocationMilestoneStatus.VALIDATED || next == AllocationMilestoneStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == AllocationMilestoneStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == AllocationMilestoneStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveValue() {
        return Math.round((double) priority * (double) bookingDate * 100.0) / 100.0;
    }

    public AllocationMilestone copy() {
        return new AllocationMilestone(
                code,
                label,
                ledgerCode,
                counterparty,
                startsAt,
                interestRate,
                valueDate,
                checksum,
                bookingDate,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
