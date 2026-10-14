package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.text.Text;

/** One forecast schedule, with what the planners need to act on it. */
public final class ForecastSchedule {
    private final String code;
    private final String name;
    private int expiresAt;
    private final int createdAt;
    private final String channel;
    private final String fiscalPeriod;
    private final double discount;
    private final String reviewer;
    private final boolean visible;
    private final double score;
    private ForecastScheduleStatus status;

    public ForecastSchedule(
            String code,
            String name,
            int expiresAt,
            int createdAt,
            String channel,
            String fiscalPeriod,
            double discount,
            String reviewer,
            boolean visible,
            double score,
            ForecastScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.channel = channel;
        this.fiscalPeriod = fiscalPeriod;
        this.discount = discount;
        this.reviewer = reviewer;
        this.visible = visible;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public String getChannel() {
        return channel;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getDiscount() {
        return discount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public ForecastScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ForecastScheduleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ForecastScheduleStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == ForecastScheduleStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) createdAt + score) * 100.0) / 100.0;
    }

    public ForecastSchedule copy() {
        return new ForecastSchedule(
                code,
                name,
                expiresAt,
                createdAt,
                channel,
                fiscalPeriod,
                discount,
                reviewer,
                visible,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
