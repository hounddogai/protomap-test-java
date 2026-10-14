package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.kit.text.Text;

/** A lenient remeasurement forecast. Its code is unique within a tenant. */
public final class LenientRemeasurementForecast {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final boolean archived;
    private final int graceDays;
    private final double approvalLimit;
    private final String timezone;
    private final String source;
    private final double score;
    private LenientRemeasurementForecastStatus status;

    public LenientRemeasurementForecast(
            String code,
            String name,
            int durationMinutes,
            boolean archived,
            int graceDays,
            double approvalLimit,
            String timezone,
            String source,
            double score,
            LenientRemeasurementForecastStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.archived = archived;
        this.graceDays = graceDays;
        this.approvalLimit = approvalLimit;
        this.timezone = timezone;
        this.source = source;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getSource() {
        return source;
    }

    public double getScore() {
        return score;
    }

    public LenientRemeasurementForecastStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRemeasurementForecastStatus status) {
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

    public boolean canMoveTo(LenientRemeasurementForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LenientRemeasurementForecastStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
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

    public void moveTo(LenientRemeasurementForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient remeasurement forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedExposure() {
        return Math.round((approvalLimit + score) * 100.0) / 100.0;
    }

    public LenientRemeasurementForecast copy() {
        return new LenientRemeasurementForecast(
                code,
                name,
                durationMinutes,
                archived,
                graceDays,
                approvalLimit,
                timezone,
                source,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
