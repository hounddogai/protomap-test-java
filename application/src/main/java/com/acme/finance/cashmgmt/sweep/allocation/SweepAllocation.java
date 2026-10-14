package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.text.Text;

/** A sweep allocation as the sweep team keeps it. */
public final class SweepAllocation {
    private final String code;
    private final String title;
    private final int graceDays;
    private final String timezone;
    private final double minimum;
    private final String source;
    private final double maximum;
    private final String notes;
    private SweepAllocationStatus status;

    public SweepAllocation(
            String code,
            String title,
            int graceDays,
            String timezone,
            double minimum,
            String source,
            double maximum,
            String notes,
            SweepAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.timezone = timezone;
        this.minimum = minimum;
        this.source = source;
        this.maximum = maximum;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getSource() {
        return source;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getNotes() {
        return notes;
    }

    public SweepAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(SweepAllocationStatus status) {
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

    public boolean canMoveTo(SweepAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SweepAllocationStatus.COMPLETED || next == SweepAllocationStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == SweepAllocationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SweepAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(maximum * (double) graceDays * 100.0) / 100.0;
    }

    public SweepAllocation copy() {
        return new SweepAllocation(code, title, graceDays, timezone, minimum, source, maximum, notes, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
