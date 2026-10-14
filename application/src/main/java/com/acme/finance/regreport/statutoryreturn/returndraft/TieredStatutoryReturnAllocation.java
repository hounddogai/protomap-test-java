package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.text.Text;

/** One tiered statutory return allocation, with what the planners need to act on it. */
public final class TieredStatutoryReturnAllocation {
    private final String code;
    private final String title;
    private final double fxRate;
    private final String label;
    private final String segment;
    private final double exposure;
    private final double margin;
    private final int windowDays;
    private TieredStatutoryReturnAllocationStatus status;

    public TieredStatutoryReturnAllocation(
            String code,
            String title,
            double fxRate,
            String label,
            String segment,
            double exposure,
            double margin,
            int windowDays,
            TieredStatutoryReturnAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.label = label;
        this.segment = segment;
        this.exposure = exposure;
        this.margin = margin;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMargin() {
        return margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public TieredStatutoryReturnAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(TieredStatutoryReturnAllocationStatus status) {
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

    public boolean canMoveTo(TieredStatutoryReturnAllocationStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TieredStatutoryReturnAllocationStatus.RUNNING;
            }
            case RUNNING -> {
                return next == TieredStatutoryReturnAllocationStatus.DONE || next == TieredStatutoryReturnAllocationStatus.FAILED;
            }
            case DONE -> {
                return next == TieredStatutoryReturnAllocationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredStatutoryReturnAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered statutory return allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "tiered statutory return allocation", code);
    }

    public double effectiveTotal() {
        return Math.round((exposure + fxRate) * 100.0) / 100.0;
    }

    public TieredStatutoryReturnAllocation copy() {
        return new TieredStatutoryReturnAllocation(
                code,
                title,
                fxRate,
                label,
                segment,
                exposure,
                margin,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
