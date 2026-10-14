package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.text.Text;

/** A exposure claim as the exposure team keeps it. */
public final class ExposureClaim {
    private final String code;
    private final String title;
    private final double budget;
    private final int capacity;
    private final int attempts;
    private final int priority;
    private ExposureClaimStatus status;

    public ExposureClaim(
            String code,
            String title,
            double budget,
            int capacity,
            int attempts,
            int priority,
            ExposureClaimStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.capacity = capacity;
        this.attempts = attempts;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getPriority() {
        return priority;
    }

    public ExposureClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureClaimStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ExposureClaimStatus.WARMING;
            }
            case WARMING -> {
                return next == ExposureClaimStatus.READY || next == ExposureClaimStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) attempts + (double) capacity) * 100.0) / 100.0;
    }

    public ExposureClaim copy() {
        return new ExposureClaim(code, title, budget, capacity, attempts, priority, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
