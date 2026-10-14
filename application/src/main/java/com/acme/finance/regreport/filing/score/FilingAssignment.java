package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.text.Text;

/** A filing assignment as the filing team keeps it. */
public final class FilingAssignment {
    private String code;
    private String label;
    private final int bookingDate;
    private final boolean archived;
    private final double margin;
    private int capacity;
    private String ownerId;
    private final double maximum;
    private final double budget;
    private FilingAssignmentStatus status;

    public FilingAssignment(
            String code,
            String label,
            int bookingDate,
            boolean archived,
            double margin,
            int capacity,
            String ownerId,
            double maximum,
            double budget,
            FilingAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.archived = archived;
        this.margin = margin;
        this.capacity = capacity;
        this.ownerId = ownerId;
        this.maximum = maximum;
        this.budget = budget;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMargin() {
        return margin;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getBudget() {
        return budget;
    }

    public FilingAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(FilingAssignmentStatus status) {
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

    public boolean canMoveTo(FilingAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FilingAssignmentStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FilingAssignmentStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == FilingAssignmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FilingAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "filing assignment", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) capacity - maximum) * 100.0) / 100.0;
    }

    public FilingAssignment copy() {
        return new FilingAssignment(
                code,
                label,
                bookingDate,
                archived,
                margin,
                capacity,
                ownerId,
                maximum,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
