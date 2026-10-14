package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.text.Text;

/** One performance obligation draft, with what the planners need to act on it. */
public final class PerformanceObligationDraft {
    private final String code;
    private final String name;
    private final int priority;
    private final int durationMinutes;
    private final String source;
    private PerformanceObligationDraftStatus status;

    public PerformanceObligationDraft(
            String code,
            String name,
            int priority,
            int durationMinutes,
            String source,
            PerformanceObligationDraftStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.durationMinutes = durationMinutes;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSource() {
        return source;
    }

    public PerformanceObligationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationDraftStatus next) {
        switch (status) {
            case NEW -> {
                return next == PerformanceObligationDraftStatus.DONE || next == PerformanceObligationDraftStatus.FAILED;
            }
            case QUEUED -> {
                return next == PerformanceObligationDraftStatus.RUNNING || next == PerformanceObligationDraftStatus.DONE;
            }
            case RUNNING -> {
                return next == PerformanceObligationDraftStatus.FAILED;
            }
            case DONE -> {
                return next == PerformanceObligationDraftStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedExposure() {
        return Math.round(((double) durationMinutes - (double) priority) * 100.0) / 100.0;
    }

    public PerformanceObligationDraft copy() {
        return new PerformanceObligationDraft(code, name, priority, durationMinutes, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
