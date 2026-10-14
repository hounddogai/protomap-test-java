package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.text.Text;

/** One sweep override, with what the planners need to act on it. */
public final class SweepOverride {
    private String code;
    private final String title;
    private final String ownerId;
    private double threshold;
    private final double fxRate;
    private SweepOverrideStatus status;

    public SweepOverride(
            String code,
            String title,
            String ownerId,
            double threshold,
            double fxRate,
            SweepOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.threshold = threshold;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getFxRate() {
        return fxRate;
    }

    public SweepOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(SweepOverrideStatus status) {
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

    public boolean canMoveTo(SweepOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == SweepOverrideStatus.RUNNING || next == SweepOverrideStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SweepOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round(threshold * fxRate * 100.0) / 100.0;
    }

    public SweepOverride copy() {
        return new SweepOverride(code, title, ownerId, threshold, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
