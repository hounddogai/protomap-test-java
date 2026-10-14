package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.text.Text;

/** The record of a validation schedule and its current status. */
public final class ValidationSchedule {
    private final String code;
    private final String label;
    private final String category;
    private final double fxRate;
    private final String region;
    private final String counterparty;
    private final boolean active;
    private final int graceDays;
    private int expiresAt;
    private final int sequence;
    private final double discount;
    private ValidationScheduleStatus status;

    public ValidationSchedule(
            String code,
            String label,
            String category,
            double fxRate,
            String region,
            String counterparty,
            boolean active,
            int graceDays,
            int expiresAt,
            int sequence,
            double discount,
            ValidationScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.fxRate = fxRate;
        this.region = region;
        this.counterparty = counterparty;
        this.active = active;
        this.graceDays = graceDays;
        this.expiresAt = expiresAt;
        this.sequence = sequence;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getRegion() {
        return region;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isActive() {
        return active;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getSequence() {
        return sequence;
    }

    public double getDiscount() {
        return discount;
    }

    public ValidationScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationScheduleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ValidationScheduleStatus.REJECTED;
            }
            case REJECTED -> {
                return next == ValidationScheduleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ValidationScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "validation schedule", code);
    }

    public double netValue() {
        return Math.round(((double) sequence - (double) graceDays) * 100.0) / 100.0;
    }

    public ValidationSchedule copy() {
        return new ValidationSchedule(
                code,
                label,
                category,
                fxRate,
                region,
                counterparty,
                active,
                graceDays,
                expiresAt,
                sequence,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
