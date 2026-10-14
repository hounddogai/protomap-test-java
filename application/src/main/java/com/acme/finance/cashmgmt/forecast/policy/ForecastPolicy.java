package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.text.Text;

/** A forecast policy. Its code is unique within a tenant. */
public final class ForecastPolicy {
    private final String code;
    private final String title;
    private final String externalRef;
    private final double minimum;
    private final int attempts;
    private final double floorValue;
    private final String timezone;
    private ForecastPolicyStatus status;

    public ForecastPolicy(
            String code,
            String title,
            String externalRef,
            double minimum,
            int attempts,
            double floorValue,
            String timezone,
            ForecastPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.minimum = minimum;
        this.attempts = attempts;
        this.floorValue = floorValue;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getTimezone() {
        return timezone;
    }

    public ForecastPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastPolicyStatus status) {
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

    public boolean canMoveTo(ForecastPolicyStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ForecastPolicyStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ForecastPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) attempts * floorValue * 100.0) / 100.0;
    }

    public ForecastPolicy copy() {
        return new ForecastPolicy(code, title, externalRef, minimum, attempts, floorValue, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
