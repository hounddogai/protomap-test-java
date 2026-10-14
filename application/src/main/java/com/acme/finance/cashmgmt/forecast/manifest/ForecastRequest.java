package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.text.Text;

/** One forecast request, with what the planners need to act on it. */
public final class ForecastRequest {
    private String code;
    private String name;
    private final double maximum;
    private final double score;
    private double cost;
    private final String ownerId;
    private final String timezone;
    private ForecastRequestStatus status;

    public ForecastRequest(
            String code,
            String name,
            double maximum,
            double score,
            double cost,
            String ownerId,
            String timezone,
            ForecastRequestStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.score = score;
        this.cost = cost;
        this.ownerId = ownerId;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getScore() {
        return score;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getTimezone() {
        return timezone;
    }

    public ForecastRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastRequestStatus status) {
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

    public boolean canMoveTo(ForecastRequestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ForecastRequestStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ForecastRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round((maximum + score) * 100.0) / 100.0;
    }

    public ForecastRequest copy() {
        return new ForecastRequest(code, name, maximum, score, cost, ownerId, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
