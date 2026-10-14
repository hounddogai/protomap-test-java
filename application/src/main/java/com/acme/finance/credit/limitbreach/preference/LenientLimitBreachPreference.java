package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.text.Text;

/** A lenient limit breach preference as the limit breach team keeps it. */
public final class LenientLimitBreachPreference {
    private final String code;
    private String label;
    private int capacity;
    private String reviewer;
    private final int bookingDate;
    private final int quantity;
    private LenientLimitBreachPreferenceStatus status;

    public LenientLimitBreachPreference(
            String code,
            String label,
            int capacity,
            String reviewer,
            int bookingDate,
            int quantity,
            LenientLimitBreachPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.reviewer = reviewer;
        this.bookingDate = bookingDate;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public LenientLimitBreachPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(LenientLimitBreachPreferenceStatus status) {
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

    public boolean canMoveTo(LenientLimitBreachPreferenceStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LenientLimitBreachPreferenceStatus.READY || next == LenientLimitBreachPreferenceStatus.DRAINING;
            }
            case WARMING -> {
                return next == LenientLimitBreachPreferenceStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientLimitBreachPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient limit breach preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((double) capacity * (double) quantity * 100.0) / 100.0;
    }

    public LenientLimitBreachPreference copy() {
        return new LenientLimitBreachPreference(code, label, capacity, reviewer, bookingDate, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
