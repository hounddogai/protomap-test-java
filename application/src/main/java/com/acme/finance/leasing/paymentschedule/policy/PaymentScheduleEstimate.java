package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.kit.text.Text;

/** A payment schedule estimate as the payment schedule team keeps it. */
public final class PaymentScheduleEstimate {
    private final String code;
    private final String label;
    private final String entityCode;
    private final double cost;
    private final String name;
    private int version;
    private final int graceDays;
    private final String title;
    private final int limit;
    private final String description;
    private PaymentScheduleEstimateStatus status;

    public PaymentScheduleEstimate(
            String code,
            String label,
            String entityCode,
            double cost,
            String name,
            int version,
            int graceDays,
            String title,
            int limit,
            String description,
            PaymentScheduleEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.cost = cost;
        this.name = name;
        this.version = version;
        this.graceDays = graceDays;
        this.title = title;
        this.limit = limit;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public String getDescription() {
        return description;
    }

    public PaymentScheduleEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleEstimateStatus status) {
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

    public boolean canMoveTo(PaymentScheduleEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PaymentScheduleEstimateStatus.IN_PROGRESS || next == PaymentScheduleEstimateStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == PaymentScheduleEstimateStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == PaymentScheduleEstimateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round((cost + (double) graceDays) * 100.0) / 100.0;
    }

    public PaymentScheduleEstimate copy() {
        return new PaymentScheduleEstimate(
                code,
                label,
                entityCode,
                cost,
                name,
                version,
                graceDays,
                title,
                limit,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
