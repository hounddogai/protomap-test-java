package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.text.Text;

/** A remeasurement target as the remeasurement team keeps it. */
public final class RemeasurementTarget {
    private String code;
    private String title;
    private int expiresAt;
    private final double amount;
    private final String description;
    private double minimum;
    private final double cost;
    private final int bookingDate;
    private RemeasurementTargetStatus status;

    public RemeasurementTarget(
            String code,
            String title,
            int expiresAt,
            double amount,
            String description,
            double minimum,
            double cost,
            int bookingDate,
            RemeasurementTargetStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.amount = amount;
        this.description = description;
        this.minimum = minimum;
        this.cost = cost;
        this.bookingDate = bookingDate;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getCost() {
        return cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public RemeasurementTargetStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementTargetStatus status) {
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

    public boolean canMoveTo(RemeasurementTargetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RemeasurementTargetStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == RemeasurementTargetStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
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

    public void moveTo(RemeasurementTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedExposure() {
        return Math.round((double) expiresAt * amount * 100.0) / 100.0;
    }

    public RemeasurementTarget copy() {
        return new RemeasurementTarget(code, title, expiresAt, amount, description, minimum, cost, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
