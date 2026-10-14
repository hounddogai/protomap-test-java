package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.text.Text;

/** A plan version forecast as the plan version team keeps it. */
public final class PlanVersionForecast {
    private final String code;
    private final String title;
    private final double discount;
    private int endsAt;
    private final double floorValue;
    private final boolean pinned;
    private final int attempts;
    private final int batchSize;
    private PlanVersionForecastStatus status;

    public PlanVersionForecast(
            String code,
            String title,
            double discount,
            int endsAt,
            double floorValue,
            boolean pinned,
            int attempts,
            int batchSize,
            PlanVersionForecastStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.endsAt = endsAt;
        this.floorValue = floorValue;
        this.pinned = pinned;
        this.attempts = attempts;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public PlanVersionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionForecastStatus status) {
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

    public boolean canMoveTo(PlanVersionForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PlanVersionForecastStatus.SUSPENDED || next == PlanVersionForecastStatus.CLOSED;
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

    public void moveTo(PlanVersionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "plan version forecast", code);
    }

    public double netExposure() {
        return Math.round(discount * (double) attempts * 100.0) / 100.0;
    }

    public PlanVersionForecast copy() {
        return new PlanVersionForecast(code, title, discount, endsAt, floorValue, pinned, attempts, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
