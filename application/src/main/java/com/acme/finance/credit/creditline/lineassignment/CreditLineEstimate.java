package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.text.Text;

/** The record of a credit line estimate and its current status. */
public final class CreditLineEstimate {
    private final String code;
    private String name;
    private final int bookingDate;
    private int version;
    private final double amount;
    private final int capacity;
    private final boolean active;
    private final int graceDays;
    private final double cost;
    private CreditLineEstimateStatus status;

    public CreditLineEstimate(
            String code,
            String name,
            int bookingDate,
            int version,
            double amount,
            int capacity,
            boolean active,
            int graceDays,
            double cost,
            CreditLineEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.version = version;
        this.amount = amount;
        this.capacity = capacity;
        this.active = active;
        this.graceDays = graceDays;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getAmount() {
        return amount;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isActive() {
        return active;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getCost() {
        return cost;
    }

    public CreditLineEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineEstimateStatus status) {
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

    public boolean canMoveTo(CreditLineEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CreditLineEstimateStatus.ACTIVE || next == CreditLineEstimateStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CreditLineEstimateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "credit line estimate", code);
    }

    public double netVolume() {
        return Math.round((cost + (double) version) * 100.0) / 100.0;
    }

    public CreditLineEstimate copy() {
        return new CreditLineEstimate(
                code,
                name,
                bookingDate,
                version,
                amount,
                capacity,
                active,
                graceDays,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
