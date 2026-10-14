package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.text.Text;

/** One nexus score, with what the planners need to act on it. */
public final class NexusScore {
    private final String code;
    private final String title;
    private final double margin;
    private final int windowDays;
    private final String checksum;
    private final int sequence;
    private NexusScoreStatus status;

    public NexusScore(
            String code,
            String title,
            double margin,
            int windowDays,
            String checksum,
            int sequence,
            NexusScoreStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.windowDays = windowDays;
        this.checksum = checksum;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getSequence() {
        return sequence;
    }

    public NexusScoreStatus getStatus() {
        return status;
    }

    public void setStatus(NexusScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusScoreStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == NexusScoreStatus.READY || next == NexusScoreStatus.DRAINING;
            }
            case READY -> {
                return next == NexusScoreStatus.DRAINING || next == NexusScoreStatus.STOPPED;
            }
            case DRAINING -> {
                return next == NexusScoreStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(NexusScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round((double) windowDays * (double) sequence * 100.0) / 100.0;
    }

    public NexusScore copy() {
        return new NexusScore(code, title, margin, windowDays, checksum, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
