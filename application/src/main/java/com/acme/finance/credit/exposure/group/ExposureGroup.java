package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.text.Text;

/** A exposure group. Its code is unique within a tenant. */
public final class ExposureGroup {
    private final String code;
    private String label;
    private final boolean pinned;
    private final double taxRate;
    private final int durationMinutes;
    private ExposureGroupStatus status;

    public ExposureGroup(
            String code,
            String label,
            boolean pinned,
            double taxRate,
            int durationMinutes,
            ExposureGroupStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.taxRate = taxRate;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public ExposureGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureGroupStatus status) {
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

    public boolean canMoveTo(ExposureGroupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ExposureGroupStatus.RESOLVED || next == ExposureGroupStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ExposureGroupStatus.RESOLVED || next == ExposureGroupStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == ExposureGroupStatus.REOPENED;
            }
            case REOPENED -> {
                return next == ExposureGroupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ExposureGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netLoad() {
        return Math.round(((double) durationMinutes + taxRate) * 100.0) / 100.0;
    }

    public ExposureGroup copy() {
        return new ExposureGroup(code, label, pinned, taxRate, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
