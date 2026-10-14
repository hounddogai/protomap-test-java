package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.text.Text;

/** One primary payment schedule item, with what the planners need to act on it. */
public final class PrimaryPaymentScheduleItem {
    private final String code;
    private final String name;
    private final int capacity;
    private final double budget;
    private final String summary;
    private final String category;
    private final boolean active;
    private final double interestRate;
    private PrimaryPaymentScheduleItemStatus status;

    public PrimaryPaymentScheduleItem(
            String code,
            String name,
            int capacity,
            double budget,
            String summary,
            String category,
            boolean active,
            double interestRate,
            PrimaryPaymentScheduleItemStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.budget = budget;
        this.summary = summary;
        this.category = category;
        this.active = active;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getBudget() {
        return budget;
    }

    public String getSummary() {
        return summary;
    }

    public String getCategory() {
        return category;
    }

    public boolean isActive() {
        return active;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public PrimaryPaymentScheduleItemStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryPaymentScheduleItemStatus status) {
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

    public boolean canMoveTo(PrimaryPaymentScheduleItemStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimaryPaymentScheduleItemStatus.VALIDATED || next == PrimaryPaymentScheduleItemStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PrimaryPaymentScheduleItemStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryPaymentScheduleItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary payment schedule item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round((budget - interestRate) * 100.0) / 100.0;
    }

    public PrimaryPaymentScheduleItem copy() {
        return new PrimaryPaymentScheduleItem(
                code,
                name,
                capacity,
                budget,
                summary,
                category,
                active,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
