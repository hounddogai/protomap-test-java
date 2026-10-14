package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.text.Text;

/** The record of a manual scenario schedule and its current status. */
public final class ManualScenarioSchedule {
    private final String code;
    private final String title;
    private final int batchSize;
    private final String label;
    private final double weight;
    private final double approvalLimit;
    private final int bookingDate;
    private final String counterparty;
    private final double cost;
    private final String locale;
    private final String costCenter;
    private ManualScenarioScheduleStatus status;

    public ManualScenarioSchedule(
            String code,
            String title,
            int batchSize,
            String label,
            double weight,
            double approvalLimit,
            int bookingDate,
            String counterparty,
            double cost,
            String locale,
            String costCenter,
            ManualScenarioScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.label = label;
        this.weight = weight;
        this.approvalLimit = approvalLimit;
        this.bookingDate = bookingDate;
        this.counterparty = counterparty;
        this.cost = cost;
        this.locale = locale;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLabel() {
        return label;
    }

    public double getWeight() {
        return weight;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getCost() {
        return cost;
    }

    public String getLocale() {
        return locale;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public ManualScenarioScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualScenarioScheduleStatus status) {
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

    public boolean canMoveTo(ManualScenarioScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ManualScenarioScheduleStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualScenarioScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual scenario schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual scenario schedule", code);
    }

    public double effectiveExposure() {
        return Math.round(cost * approvalLimit * 100.0) / 100.0;
    }

    public ManualScenarioSchedule copy() {
        return new ManualScenarioSchedule(
                code,
                title,
                batchSize,
                label,
                weight,
                approvalLimit,
                bookingDate,
                counterparty,
                cost,
                locale,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
