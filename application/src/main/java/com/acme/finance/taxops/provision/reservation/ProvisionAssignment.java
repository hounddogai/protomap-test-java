package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.text.Text;

/** One provision assignment, with what the planners need to act on it. */
public final class ProvisionAssignment {
    private final String code;
    private final String label;
    private int revision;
    private final String checksum;
    private final double discount;
    private final int tenorDays;
    private final int bookingDate;
    private final int capacity;
    private final boolean archived;
    private final int quantity;
    private int endsAt;
    private ProvisionAssignmentStatus status;

    public ProvisionAssignment(
            String code,
            String label,
            int revision,
            String checksum,
            double discount,
            int tenorDays,
            int bookingDate,
            int capacity,
            boolean archived,
            int quantity,
            int endsAt,
            ProvisionAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.checksum = checksum;
        this.discount = discount;
        this.tenorDays = tenorDays;
        this.bookingDate = bookingDate;
        this.capacity = capacity;
        this.archived = archived;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getDiscount() {
        return discount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public ProvisionAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionAssignmentStatus status) {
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

    public boolean canMoveTo(ProvisionAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ProvisionAssignmentStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == ProvisionAssignmentStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "provision assignment", code);
    }

    public double effectiveValue() {
        return Math.round(((double) revision - (double) tenorDays) * 100.0) / 100.0;
    }

    public ProvisionAssignment copy() {
        return new ProvisionAssignment(
                code,
                label,
                revision,
                checksum,
                discount,
                tenorDays,
                bookingDate,
                capacity,
                archived,
                quantity,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
