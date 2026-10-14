package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule window and its current status. */
public final class PaymentScheduleWindow {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final double minimum;
    private final boolean approved;
    private final boolean archived;
    private int createdAt;
    private PaymentScheduleWindowStatus status;

    public PaymentScheduleWindow(
            String code,
            String name,
            String fiscalPeriod,
            double minimum,
            boolean approved,
            boolean archived,
            int createdAt,
            PaymentScheduleWindowStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.minimum = minimum;
        this.approved = approved;
        this.archived = archived;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public PaymentScheduleWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleWindowStatus status) {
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

    public boolean canMoveTo(PaymentScheduleWindowStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PaymentScheduleWindowStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == PaymentScheduleWindowStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == PaymentScheduleWindowStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "payment schedule window", code);
    }

    public double effectiveLoad() {
        return Math.round((minimum + (double) createdAt) * 100.0) / 100.0;
    }

    public PaymentScheduleWindow copy() {
        return new PaymentScheduleWindow(code, name, fiscalPeriod, minimum, approved, archived, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
