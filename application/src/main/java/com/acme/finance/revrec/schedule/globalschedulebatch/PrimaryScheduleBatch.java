package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.text.Text;

/** A primary schedule batch. Its code is unique within a tenant. */
public final class PrimaryScheduleBatch {
    private final String code;
    private String title;
    private String notes;
    private final int capacity;
    private double approvalLimit;
    private final String category;
    private PrimaryScheduleBatchStatus status;

    public PrimaryScheduleBatch(
            String code,
            String title,
            String notes,
            int capacity,
            double approvalLimit,
            String category,
            PrimaryScheduleBatchStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.capacity = capacity;
        this.approvalLimit = approvalLimit;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getCategory() {
        return category;
    }

    public PrimaryScheduleBatchStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryScheduleBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryScheduleBatchStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PrimaryScheduleBatchStatus.ACTIVE || next == PrimaryScheduleBatchStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PrimaryScheduleBatchStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryScheduleBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary schedule batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) capacity + approvalLimit) * 100.0) / 100.0;
    }

    public PrimaryScheduleBatch copy() {
        return new PrimaryScheduleBatch(code, title, notes, capacity, approvalLimit, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
