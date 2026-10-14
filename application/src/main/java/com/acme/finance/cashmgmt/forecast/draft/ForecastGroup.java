package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.text.Text;

/** A forecast group as the forecast team keeps it. */
public final class ForecastGroup {
    private final String code;
    private final String label;
    private final double weight;
    private String checksum;
    private int attempts;
    private int revision;
    private double discount;
    private final double ceiling;
    private final int batchSize;
    private final int priority;
    private ForecastGroupStatus status;

    public ForecastGroup(
            String code,
            String label,
            double weight,
            String checksum,
            int attempts,
            int revision,
            double discount,
            double ceiling,
            int batchSize,
            int priority,
            ForecastGroupStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.checksum = checksum;
        this.attempts = attempts;
        this.revision = revision;
        this.discount = discount;
        this.ceiling = ceiling;
        this.batchSize = batchSize;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getWeight() {
        return weight;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getPriority() {
        return priority;
    }

    public ForecastGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastGroupStatus status) {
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

    public boolean canMoveTo(ForecastGroupStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ForecastGroupStatus.PENDING || next == ForecastGroupStatus.CLOSED;
            }
            case PENDING -> {
                return next == ForecastGroupStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == ForecastGroupStatus.SUSPENDED || next == ForecastGroupStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) revision + discount) * 100.0) / 100.0;
    }

    public ForecastGroup copy() {
        return new ForecastGroup(
                code,
                label,
                weight,
                checksum,
                attempts,
                revision,
                discount,
                ceiling,
                batchSize,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
