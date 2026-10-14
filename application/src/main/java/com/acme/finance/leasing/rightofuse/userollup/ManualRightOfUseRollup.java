package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.text.Text;

/** One manual right of use rollup, with what the planners need to act on it. */
public final class ManualRightOfUseRollup {
    private final String code;
    private String name;
    private int capacity;
    private final double fxRate;
    private String timezone;
    private final String externalRef;
    private final double ceiling;
    private double exposure;
    private final double budget;
    private ManualRightOfUseRollupStatus status;

    public ManualRightOfUseRollup(
            String code,
            String name,
            int capacity,
            double fxRate,
            String timezone,
            String externalRef,
            double ceiling,
            double exposure,
            double budget,
            ManualRightOfUseRollupStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.fxRate = fxRate;
        this.timezone = timezone;
        this.externalRef = externalRef;
        this.ceiling = ceiling;
        this.exposure = exposure;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getBudget() {
        return budget;
    }

    public ManualRightOfUseRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRightOfUseRollupStatus status) {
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

    public boolean canMoveTo(ManualRightOfUseRollupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ManualRightOfUseRollupStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == ManualRightOfUseRollupStatus.PUBLISHED || next == ManualRightOfUseRollupStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ManualRightOfUseRollupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualRightOfUseRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual right of use rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((budget + ceiling) * 100.0) / 100.0;
    }

    public ManualRightOfUseRollup copy() {
        return new ManualRightOfUseRollup(
                code,
                name,
                capacity,
                fxRate,
                timezone,
                externalRef,
                ceiling,
                exposure,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
