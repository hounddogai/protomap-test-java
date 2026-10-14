package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.text.Text;

/** One pending submission override, with what the planners need to act on it. */
public final class PendingSubmissionOverride {
    private final String code;
    private final String title;
    private final double ceiling;
    private final int capacity;
    private final double cost;
    private final String notes;
    private PendingSubmissionOverrideStatus status;

    public PendingSubmissionOverride(
            String code,
            String title,
            double ceiling,
            int capacity,
            double cost,
            String notes,
            PendingSubmissionOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.capacity = capacity;
        this.cost = cost;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getCost() {
        return cost;
    }

    public String getNotes() {
        return notes;
    }

    public PendingSubmissionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PendingSubmissionOverrideStatus status) {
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

    public boolean canMoveTo(PendingSubmissionOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PendingSubmissionOverrideStatus.REOPENED;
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
                return next == PendingSubmissionOverrideStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PendingSubmissionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending submission override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round(ceiling * (double) capacity * 100.0) / 100.0;
    }

    public PendingSubmissionOverride copy() {
        return new PendingSubmissionOverride(code, title, ceiling, capacity, cost, notes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
