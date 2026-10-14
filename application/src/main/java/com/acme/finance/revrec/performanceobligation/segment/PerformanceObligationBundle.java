package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.text.Text;

/** A performance obligation bundle. Its code is unique within a tenant. */
public final class PerformanceObligationBundle {
    private final String code;
    private final String label;
    private final int graceDays;
    private final double interestRate;
    private final String timezone;
    private final boolean pinned;
    private PerformanceObligationBundleStatus status;

    public PerformanceObligationBundle(
            String code,
            String label,
            int graceDays,
            double interestRate,
            String timezone,
            boolean pinned,
            PerformanceObligationBundleStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.interestRate = interestRate;
        this.timezone = timezone;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isPinned() {
        return pinned;
    }

    public PerformanceObligationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationBundleStatus status) {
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

    public boolean canMoveTo(PerformanceObligationBundleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PerformanceObligationBundleStatus.DRAINING;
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
                return next == PerformanceObligationBundleStatus.DRAINING || next == PerformanceObligationBundleStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PerformanceObligationBundleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "performance obligation bundle", code);
    }

    public double adjustedLoad() {
        return Math.round(interestRate * (double) graceDays * 100.0) / 100.0;
    }

    public PerformanceObligationBundle copy() {
        return new PerformanceObligationBundle(code, label, graceDays, interestRate, timezone, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
