package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.text.Text;

/** A fallback sweep override as the sweep team keeps it. */
public final class FallbackSweepOverride {
    private String code;
    private final String name;
    private final boolean archived;
    private final double exposure;
    private String timezone;
    private final int sequence;
    private FallbackSweepOverrideStatus status;

    public FallbackSweepOverride(
            String code,
            String name,
            boolean archived,
            double exposure,
            String timezone,
            int sequence,
            FallbackSweepOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.exposure = exposure;
        this.timezone = timezone;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getExposure() {
        return exposure;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getSequence() {
        return sequence;
    }

    public FallbackSweepOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackSweepOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackSweepOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == FallbackSweepOverrideStatus.SUSPENDED || next == FallbackSweepOverrideStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == FallbackSweepOverrideStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FallbackSweepOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback sweep override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedExposure() {
        return Math.round(exposure * (double) sequence * 100.0) / 100.0;
    }

    public FallbackSweepOverride copy() {
        return new FallbackSweepOverride(code, name, archived, exposure, timezone, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
