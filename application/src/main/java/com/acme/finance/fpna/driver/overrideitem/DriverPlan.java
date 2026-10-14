package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.text.Text;

/** One driver plan, with what the planners need to act on it. */
public final class DriverPlan {
    private final String code;
    private final String title;
    private String channel;
    private final boolean archived;
    private String segment;
    private final int attempts;
    private final String timezone;
    private final double margin;
    private final double ceiling;
    private DriverPlanStatus status;

    public DriverPlan(
            String code,
            String title,
            String channel,
            boolean archived,
            String segment,
            int attempts,
            String timezone,
            double margin,
            double ceiling,
            DriverPlanStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.archived = archived;
        this.segment = segment;
        this.attempts = attempts;
        this.timezone = timezone;
        this.margin = margin;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getMargin() {
        return margin;
    }

    public double getCeiling() {
        return ceiling;
    }

    public DriverPlanStatus getStatus() {
        return status;
    }

    public void setStatus(DriverPlanStatus status) {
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

    public boolean canMoveTo(DriverPlanStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == DriverPlanStatus.IN_PROGRESS || next == DriverPlanStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == DriverPlanStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DriverPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "driver plan", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) attempts - ceiling) * 100.0) / 100.0;
    }

    public DriverPlan copy() {
        return new DriverPlan(code, title, channel, archived, segment, attempts, timezone, margin, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
