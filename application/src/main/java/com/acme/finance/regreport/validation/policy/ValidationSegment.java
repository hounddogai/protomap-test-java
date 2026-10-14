package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.text.Text;

/** A validation segment as the validation team keeps it. */
public final class ValidationSegment {
    private final String code;
    private final String title;
    private final double rate;
    private final String costCenter;
    private final double amount;
    private final boolean active;
    private final int quantity;
    private final String category;
    private final double weight;
    private final int tenorDays;
    private final int bookingDate;
    private ValidationSegmentStatus status;

    public ValidationSegment(
            String code,
            String title,
            double rate,
            String costCenter,
            double amount,
            boolean active,
            int quantity,
            String category,
            double weight,
            int tenorDays,
            int bookingDate,
            ValidationSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.costCenter = costCenter;
        this.amount = amount;
        this.active = active;
        this.quantity = quantity;
        this.category = category;
        this.weight = weight;
        this.tenorDays = tenorDays;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isActive() {
        return active;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    public double getWeight() {
        return weight;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ValidationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationSegmentStatus status) {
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

    public boolean canMoveTo(ValidationSegmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ValidationSegmentStatus.ACTIVE || next == ValidationSegmentStatus.CLOSED;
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

    public void moveTo(ValidationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netExposure() {
        return Math.round((double) bookingDate * amount * 100.0) / 100.0;
    }

    public ValidationSegment copy() {
        return new ValidationSegment(
                code,
                title,
                rate,
                costCenter,
                amount,
                active,
                quantity,
                category,
                weight,
                tenorDays,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
