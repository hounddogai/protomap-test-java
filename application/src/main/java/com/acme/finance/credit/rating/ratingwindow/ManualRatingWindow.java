package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.text.Text;

/** One manual rating window, with what the planners need to act on it. */
public final class ManualRatingWindow {
    private String code;
    private String label;
    private final String reviewer;
    private int sequence;
    private final double floorValue;
    private final boolean pinned;
    private ManualRatingWindowStatus status;

    public ManualRatingWindow(
            String code,
            String label,
            String reviewer,
            int sequence,
            double floorValue,
            boolean pinned,
            ManualRatingWindowStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.sequence = sequence;
        this.floorValue = floorValue;
        this.pinned = pinned;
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

    public String getReviewer() {
        return reviewer;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ManualRatingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRatingWindowStatus status) {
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

    public boolean canMoveTo(ManualRatingWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ManualRatingWindowStatus.SUSPENDED || next == ManualRatingWindowStatus.CLOSED;
            }
            case PENDING -> {
                return next == ManualRatingWindowStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == ManualRatingWindowStatus.SUSPENDED || next == ManualRatingWindowStatus.CLOSED;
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

    public void moveTo(ManualRatingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual rating window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedVolume() {
        return Math.round((floorValue + (double) sequence) * 100.0) / 100.0;
    }

    public ManualRatingWindow copy() {
        return new ManualRatingWindow(code, label, reviewer, sequence, floorValue, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
