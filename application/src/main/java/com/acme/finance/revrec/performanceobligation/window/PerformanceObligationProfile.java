package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.text.Text;

/** A performance obligation profile. Its code is unique within a tenant. */
public final class PerformanceObligationProfile {
    private final String code;
    private final String title;
    private final int sequence;
    private final boolean visible;
    private final double minimum;
    private final int windowDays;
    private final boolean pinned;
    private PerformanceObligationProfileStatus status;

    public PerformanceObligationProfile(
            String code,
            String title,
            int sequence,
            boolean visible,
            double minimum,
            int windowDays,
            boolean pinned,
            PerformanceObligationProfileStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.visible = visible;
        this.minimum = minimum;
        this.windowDays = windowDays;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public PerformanceObligationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationProfileStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PerformanceObligationProfileStatus.REJECTED;
            }
            case REJECTED -> {
                return next == PerformanceObligationProfileStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "performance obligation profile", code);
    }

    public double netTotal() {
        return Math.round((minimum - (double) sequence) * 100.0) / 100.0;
    }

    public PerformanceObligationProfile copy() {
        return new PerformanceObligationProfile(code, title, sequence, visible, minimum, windowDays, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
