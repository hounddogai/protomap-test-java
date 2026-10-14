package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.text.Text;

/** The record of a allocation policy and its current status. */
public final class AllocationPolicy {
    private final String code;
    private final String label;
    private String timezone;
    private double exposure;
    private int tenorDays;
    private double ceiling;
    private final double floorValue;
    private AllocationPolicyStatus status;

    public AllocationPolicy(
            String code,
            String label,
            String timezone,
            double exposure,
            int tenorDays,
            double ceiling,
            double floorValue,
            AllocationPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.exposure = exposure;
        this.tenorDays = tenorDays;
        this.ceiling = ceiling;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public AllocationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationPolicyStatus status) {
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

    public boolean canMoveTo(AllocationPolicyStatus next) {
        switch (status) {
            case NEW -> {
                return next == AllocationPolicyStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == AllocationPolicyStatus.DONE;
            }
            case DONE -> {
                return next == AllocationPolicyStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AllocationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "allocation policy", code);
    }

    public double effectiveTotal() {
        return Math.round((floorValue - (double) tenorDays) * 100.0) / 100.0;
    }

    public AllocationPolicy copy() {
        return new AllocationPolicy(code, label, timezone, exposure, tenorDays, ceiling, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
