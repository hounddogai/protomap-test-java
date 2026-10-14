package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.text.Text;

/** A primary forecast review. Its code is unique within a tenant. */
public final class PrimaryForecastReview {
    private final String code;
    private String title;
    private int createdAt;
    private final int valueDate;
    private final boolean active;
    private final boolean pinned;
    private final String ownerId;
    private double minimum;
    private PrimaryForecastReviewStatus status;

    public PrimaryForecastReview(
            String code,
            String title,
            int createdAt,
            int valueDate,
            boolean active,
            boolean pinned,
            String ownerId,
            double minimum,
            PrimaryForecastReviewStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.valueDate = valueDate;
        this.active = active;
        this.pinned = pinned;
        this.ownerId = ownerId;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public PrimaryForecastReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryForecastReviewStatus status) {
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

    public boolean canMoveTo(PrimaryForecastReviewStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PrimaryForecastReviewStatus.DRAINING;
            }
            case DRAINING -> {
                return next == PrimaryForecastReviewStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryForecastReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary forecast review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) createdAt + minimum) * 100.0) / 100.0;
    }

    public PrimaryForecastReview copy() {
        return new PrimaryForecastReview(code, title, createdAt, valueDate, active, pinned, ownerId, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
