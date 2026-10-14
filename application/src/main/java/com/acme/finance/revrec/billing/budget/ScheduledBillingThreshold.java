package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.text.Text;

/** One scheduled billing threshold, with what the planners need to act on it. */
public final class ScheduledBillingThreshold {
    private final String code;
    private final String title;
    private final boolean active;
    private int sequence;
    private final double discount;
    private double fxRate;
    private int batchSize;
    private final int attempts;
    private final int tenorDays;
    private final String unit;
    private ScheduledBillingThresholdStatus status;

    public ScheduledBillingThreshold(
            String code,
            String title,
            boolean active,
            int sequence,
            double discount,
            double fxRate,
            int batchSize,
            int attempts,
            int tenorDays,
            String unit,
            ScheduledBillingThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.sequence = sequence;
        this.discount = discount;
        this.fxRate = fxRate;
        this.batchSize = batchSize;
        this.attempts = attempts;
        this.tenorDays = tenorDays;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getUnit() {
        return unit;
    }

    public ScheduledBillingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledBillingThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledBillingThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ScheduledBillingThresholdStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledBillingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled billing threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled billing threshold", code);
    }

    public double adjustedValue() {
        return Math.round((discount - (double) tenorDays) * 100.0) / 100.0;
    }

    public ScheduledBillingThreshold copy() {
        return new ScheduledBillingThreshold(
                code,
                title,
                active,
                sequence,
                discount,
                fxRate,
                batchSize,
                attempts,
                tenorDays,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
