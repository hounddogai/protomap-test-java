package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.kit.text.Text;

/** One rolling pool digest, with what the planners need to act on it. */
public final class RollingPoolDigest {
    private final String code;
    private final String label;
    private final boolean pinned;
    private final double threshold;
    private final int valueDate;
    private RollingPoolDigestStatus status;

    public RollingPoolDigest(
            String code,
            String label,
            boolean pinned,
            double threshold,
            int valueDate,
            RollingPoolDigestStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.threshold = threshold;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getValueDate() {
        return valueDate;
    }

    public RollingPoolDigestStatus getStatus() {
        return status;
    }

    public void setStatus(RollingPoolDigestStatus status) {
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

    public boolean canMoveTo(RollingPoolDigestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RollingPoolDigestStatus.IN_REVIEW || next == RollingPoolDigestStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RollingPoolDigestStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingPoolDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling pool digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) valueDate - threshold) * 100.0) / 100.0;
    }

    public RollingPoolDigest copy() {
        return new RollingPoolDigest(code, label, pinned, threshold, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
