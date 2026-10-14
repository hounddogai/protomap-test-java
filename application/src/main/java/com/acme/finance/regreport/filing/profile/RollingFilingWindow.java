package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.text.Text;

/** The record of a rolling filing window and its current status. */
public final class RollingFilingWindow {
    private final String code;
    private final String name;
    private final String source;
    private final int windowDays;
    private final int sequence;
    private final String costCenter;
    private int endsAt;
    private final int priority;
    private RollingFilingWindowStatus status;

    public RollingFilingWindow(
            String code,
            String name,
            String source,
            int windowDays,
            int sequence,
            String costCenter,
            int endsAt,
            int priority,
            RollingFilingWindowStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.windowDays = windowDays;
        this.sequence = sequence;
        this.costCenter = costCenter;
        this.endsAt = endsAt;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getPriority() {
        return priority;
    }

    public RollingFilingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(RollingFilingWindowStatus status) {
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

    public boolean canMoveTo(RollingFilingWindowStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RollingFilingWindowStatus.REOPENED || next == RollingFilingWindowStatus.ARCHIVED;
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

    public void moveTo(RollingFilingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling filing window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling filing window", code);
    }

    public double netValue() {
        return Math.round(((double) windowDays - (double) sequence) * 100.0) / 100.0;
    }

    public RollingFilingWindow copy() {
        return new RollingFilingWindow(code, name, source, windowDays, sequence, costCenter, endsAt, priority, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
