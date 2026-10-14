package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;

/** One capped filing allocation, with what the planners need to act on it. */
public final class CappedFilingAllocation {
    private final String code;
    private final String title;
    private final String reviewer;
    private final String category;
    private final int attempts;
    private final String counterparty;
    private final int priority;
    private final String checksum;
    private CappedFilingAllocationStatus status;

    public CappedFilingAllocation(
            String code,
            String title,
            String reviewer,
            String category,
            int attempts,
            String counterparty,
            int priority,
            String checksum,
            CappedFilingAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.category = category;
        this.attempts = attempts;
        this.counterparty = counterparty;
        this.priority = priority;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCategory() {
        return category;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getPriority() {
        return priority;
    }

    public String getChecksum() {
        return checksum;
    }

    public CappedFilingAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(CappedFilingAllocationStatus status) {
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

    public boolean canMoveTo(CappedFilingAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == CappedFilingAllocationStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == CappedFilingAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedFilingAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped filing allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) priority - (double) attempts) * 100.0) / 100.0;
    }

    public CappedFilingAllocation copy() {
        return new CappedFilingAllocation(
                code,
                title,
                reviewer,
                category,
                attempts,
                counterparty,
                priority,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
