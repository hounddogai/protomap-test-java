package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.text.Text;

/** A consolidation cycle. Its code is unique within a tenant. */
public final class ConsolidationCycle {
    private final String code;
    private final String label;
    private final String reviewer;
    private final double score;
    private final String checksum;
    private int endsAt;
    private final double budget;
    private final int bookingDate;
    private final double principal;
    private final int capacity;
    private ConsolidationCycleStatus status;

    public ConsolidationCycle(
            String code,
            String label,
            String reviewer,
            double score,
            String checksum,
            int endsAt,
            double budget,
            int bookingDate,
            double principal,
            int capacity,
            ConsolidationCycleStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.score = score;
        this.checksum = checksum;
        this.endsAt = endsAt;
        this.budget = budget;
        this.bookingDate = bookingDate;
        this.principal = principal;
        this.capacity = capacity;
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

    public double getScore() {
        return score;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getBudget() {
        return budget;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getCapacity() {
        return capacity;
    }

    public ConsolidationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationCycleStatus status) {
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

    public boolean canMoveTo(ConsolidationCycleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ConsolidationCycleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == ConsolidationCycleStatus.RESOLVED || next == ConsolidationCycleStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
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

    public void moveTo(ConsolidationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedValue() {
        return Math.round(principal * (double) capacity * 100.0) / 100.0;
    }

    public ConsolidationCycle copy() {
        return new ConsolidationCycle(
                code,
                label,
                reviewer,
                score,
                checksum,
                endsAt,
                budget,
                bookingDate,
                principal,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
