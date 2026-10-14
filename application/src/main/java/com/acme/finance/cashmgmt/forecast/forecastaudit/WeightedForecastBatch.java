package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.text.Text;

/** A weighted forecast batch. Its code is unique within a tenant. */
public final class WeightedForecastBatch {
    private final String code;
    private final String title;
    private int startsAt;
    private final boolean approved;
    private int createdAt;
    private String channel;
    private WeightedForecastBatchStatus status;

    public WeightedForecastBatch(
            String code,
            String title,
            int startsAt,
            boolean approved,
            int createdAt,
            String channel,
            WeightedForecastBatchStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.approved = approved;
        this.createdAt = createdAt;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public WeightedForecastBatchStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedForecastBatchStatus status) {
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

    public boolean canMoveTo(WeightedForecastBatchStatus next) {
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
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == WeightedForecastBatchStatus.SUSPENDED;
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

    public void moveTo(WeightedForecastBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted forecast batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netExposure() {
        return Math.round(((double) startsAt + (double) createdAt) * 100.0) / 100.0;
    }

    public WeightedForecastBatch copy() {
        return new WeightedForecastBatch(code, title, startsAt, approved, createdAt, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
