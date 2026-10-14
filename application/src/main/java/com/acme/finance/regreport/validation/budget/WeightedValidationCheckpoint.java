package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.text.Text;

/** One weighted validation checkpoint, with what the planners need to act on it. */
public final class WeightedValidationCheckpoint {
    private String code;
    private final String title;
    private double fxRate;
    private final double amount;
    private final int limit;
    private WeightedValidationCheckpointStatus status;

    public WeightedValidationCheckpoint(
            String code,
            String title,
            double fxRate,
            double amount,
            int limit,
            WeightedValidationCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.amount = amount;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getAmount() {
        return amount;
    }

    public int getLimit() {
        return limit;
    }

    public WeightedValidationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedValidationCheckpointStatus status) {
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

    public boolean canMoveTo(WeightedValidationCheckpointStatus next) {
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
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == WeightedValidationCheckpointStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == WeightedValidationCheckpointStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WeightedValidationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted validation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedValue() {
        return Math.round(amount * fxRate * 100.0) / 100.0;
    }

    public WeightedValidationCheckpoint copy() {
        return new WeightedValidationCheckpoint(code, title, fxRate, amount, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
