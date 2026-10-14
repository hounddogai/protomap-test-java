package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.text.Text;

/** One batched renewal schedule, with what the planners need to act on it. */
public final class BatchedRenewalSchedule {
    private String code;
    private final String name;
    private int bookingDate;
    private final int priority;
    private final double ratio;
    private final double interestRate;
    private final double cost;
    private final boolean pinned;
    private final String reviewer;
    private final int quantity;
    private BatchedRenewalScheduleStatus status;

    public BatchedRenewalSchedule(
            String code,
            String name,
            int bookingDate,
            int priority,
            double ratio,
            double interestRate,
            double cost,
            boolean pinned,
            String reviewer,
            int quantity,
            BatchedRenewalScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.priority = priority;
        this.ratio = ratio;
        this.interestRate = interestRate;
        this.cost = cost;
        this.pinned = pinned;
        this.reviewer = reviewer;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getPriority() {
        return priority;
    }

    public double getRatio() {
        return ratio;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getCost() {
        return cost;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getQuantity() {
        return quantity;
    }

    public BatchedRenewalScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedRenewalScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedRenewalScheduleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedRenewalScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched renewal schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) bookingDate - (double) quantity) * 100.0) / 100.0;
    }

    public BatchedRenewalSchedule copy() {
        return new BatchedRenewalSchedule(
                code,
                name,
                bookingDate,
                priority,
                ratio,
                interestRate,
                cost,
                pinned,
                reviewer,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
