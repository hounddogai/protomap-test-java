package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a weighted allocation entry and its current status. */
public final class WeightedAllocationEntry {
    private String code;
    private String title;
    private double rate;
    private final boolean approved;
    private int priority;
    private WeightedAllocationEntryStatus status;

    public WeightedAllocationEntry(
            String code,
            String title,
            double rate,
            boolean approved,
            int priority,
            WeightedAllocationEntryStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.approved = approved;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public WeightedAllocationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAllocationEntryStatus status) {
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

    public boolean canMoveTo(WeightedAllocationEntryStatus next) {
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
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == WeightedAllocationEntryStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == WeightedAllocationEntryStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(WeightedAllocationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted allocation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted allocation entry", code);
    }

    public double adjustedTotal() {
        return Math.round(rate * (double) priority * 100.0) / 100.0;
    }

    public WeightedAllocationEntry copy() {
        return new WeightedAllocationEntry(code, title, rate, approved, priority, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
