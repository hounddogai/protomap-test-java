package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a weighted payment schedule override and its current status. */
public final class WeightedPaymentScheduleOverride {
    private String code;
    private final String label;
    private String name;
    private final double threshold;
    private String contactEmail;
    private final int priority;
    private final int valueDate;
    private final int windowDays;
    private final int tenorDays;
    private final boolean approved;
    private WeightedPaymentScheduleOverrideStatus status;

    public WeightedPaymentScheduleOverride(
            String code,
            String label,
            String name,
            double threshold,
            String contactEmail,
            int priority,
            int valueDate,
            int windowDays,
            int tenorDays,
            boolean approved,
            WeightedPaymentScheduleOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.threshold = threshold;
        this.contactEmail = contactEmail;
        this.priority = priority;
        this.valueDate = valueDate;
        this.windowDays = windowDays;
        this.tenorDays = tenorDays;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getPriority() {
        return priority;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isApproved() {
        return approved;
    }

    public WeightedPaymentScheduleOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPaymentScheduleOverrideStatus status) {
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

    public boolean canMoveTo(WeightedPaymentScheduleOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == WeightedPaymentScheduleOverrideStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedPaymentScheduleOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted payment schedule override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted payment schedule override", code);
    }

    public double projectedTotal() {
        return Math.round(threshold * (double) tenorDays * 100.0) / 100.0;
    }

    public WeightedPaymentScheduleOverride copy() {
        return new WeightedPaymentScheduleOverride(
                code,
                label,
                name,
                threshold,
                contactEmail,
                priority,
                valueDate,
                windowDays,
                tenorDays,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
