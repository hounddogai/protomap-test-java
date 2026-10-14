package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.text.Text;

/** A amortization mapping. Its code is unique within a tenant. */
public final class AmortizationMapping {
    private final String code;
    private final String title;
    private final int durationMinutes;
    private final double ceiling;
    private final int priority;
    private final double margin;
    private final double exposure;
    private AmortizationMappingStatus status;

    public AmortizationMapping(
            String code,
            String title,
            int durationMinutes,
            double ceiling,
            int priority,
            double margin,
            double exposure,
            AmortizationMappingStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.ceiling = ceiling;
        this.priority = priority;
        this.margin = margin;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getPriority() {
        return priority;
    }

    public double getMargin() {
        return margin;
    }

    public double getExposure() {
        return exposure;
    }

    public AmortizationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationMappingStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "amortization mapping", code);
    }

    public double weightedVolume() {
        return Math.round(((double) priority - (double) durationMinutes) * 100.0) / 100.0;
    }

    public AmortizationMapping copy() {
        return new AmortizationMapping(code, title, durationMinutes, ceiling, priority, margin, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
