package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.text.Text;

/** One lenient sweep override, with what the planners need to act on it. */
public final class LenientSweepOverride {
    private final String code;
    private final String name;
    private final String timezone;
    private final String category;
    private final int windowDays;
    private LenientSweepOverrideStatus status;

    public LenientSweepOverride(
            String code,
            String name,
            String timezone,
            String category,
            int windowDays,
            LenientSweepOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.category = category;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCategory() {
        return category;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public LenientSweepOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(LenientSweepOverrideStatus status) {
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

    public boolean canMoveTo(LenientSweepOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientSweepOverrideStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LenientSweepOverrideStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientSweepOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient sweep override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) windowDays;
    }

    public LenientSweepOverride copy() {
        return new LenientSweepOverride(code, name, timezone, category, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
