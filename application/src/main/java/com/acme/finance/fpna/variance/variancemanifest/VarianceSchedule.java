package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.text.Text;

/** One variance schedule, with what the planners need to act on it. */
public final class VarianceSchedule {
    private final String code;
    private final String title;
    private final String name;
    private final double minimum;
    private final double maximum;
    private final String timezone;
    private int createdAt;
    private VarianceScheduleStatus status;

    public VarianceSchedule(
            String code,
            String title,
            String name,
            double minimum,
            double maximum,
            String timezone,
            int createdAt,
            VarianceScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.minimum = minimum;
        this.maximum = maximum;
        this.timezone = timezone;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public VarianceScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceScheduleStatus status) {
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

    public boolean canMoveTo(VarianceScheduleStatus next) {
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

    public void moveTo(VarianceScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedTotal() {
        return Math.round((minimum - maximum) * 100.0) / 100.0;
    }

    public VarianceSchedule copy() {
        return new VarianceSchedule(code, title, name, minimum, maximum, timezone, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
