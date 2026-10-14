package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;

/** One lenient commitment bundle, with what the planners need to act on it. */
public final class LenientCommitmentBundle {
    private String code;
    private String label;
    private int capacity;
    private final boolean visible;
    private final double ratio;
    private final int durationMinutes;
    private LenientCommitmentBundleStatus status;

    public LenientCommitmentBundle(
            String code,
            String label,
            int capacity,
            boolean visible,
            double ratio,
            int durationMinutes,
            LenientCommitmentBundleStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.visible = visible;
        this.ratio = ratio;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getRatio() {
        return ratio;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public LenientCommitmentBundleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCommitmentBundleStatus status) {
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

    public boolean canMoveTo(LenientCommitmentBundleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LenientCommitmentBundleStatus.ACTIVE;
            }
            case PENDING -> {
                return next == LenientCommitmentBundleStatus.ACTIVE || next == LenientCommitmentBundleStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == LenientCommitmentBundleStatus.SUSPENDED || next == LenientCommitmentBundleStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientCommitmentBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient commitment bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedVolume() {
        return Math.round((ratio + (double) durationMinutes) * 100.0) / 100.0;
    }

    public LenientCommitmentBundle copy() {
        return new LenientCommitmentBundle(code, label, capacity, visible, ratio, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
