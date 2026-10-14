package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.text.Text;

/** The record of a fallback performance obligation entry and its current status. */
public final class FallbackPerformanceObligationEntry {
    private final String code;
    private final String label;
    private final String phone;
    private final String region;
    private final int attempts;
    private final double margin;
    private final double exposure;
    private FallbackPerformanceObligationEntryStatus status;

    public FallbackPerformanceObligationEntry(
            String code,
            String label,
            String phone,
            String region,
            int attempts,
            double margin,
            double exposure,
            FallbackPerformanceObligationEntryStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.region = region;
        this.attempts = attempts;
        this.margin = margin;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public String getRegion() {
        return region;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMargin() {
        return margin;
    }

    public double getExposure() {
        return exposure;
    }

    public FallbackPerformanceObligationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPerformanceObligationEntryStatus status) {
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

    public boolean canMoveTo(FallbackPerformanceObligationEntryStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FallbackPerformanceObligationEntryStatus.COMPLETED || next == FallbackPerformanceObligationEntryStatus.CANCELLED;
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

    public void moveTo(FallbackPerformanceObligationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback performance obligation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveTotal() {
        return Math.round((margin - exposure) * 100.0) / 100.0;
    }

    public FallbackPerformanceObligationEntry copy() {
        return new FallbackPerformanceObligationEntry(code, label, phone, region, attempts, margin, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
