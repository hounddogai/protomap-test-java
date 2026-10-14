package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;

/** A nav draft as the nav team keeps it. */
public final class NavDraft {
    private String code;
    private final String label;
    private final boolean pinned;
    private double threshold;
    private final double ratio;
    private final int limit;
    private final String channel;
    private int batchSize;
    private final int durationMinutes;
    private int createdAt;
    private final String notes;
    private NavDraftStatus status;

    public NavDraft(
            String code,
            String label,
            boolean pinned,
            double threshold,
            double ratio,
            int limit,
            String channel,
            int batchSize,
            int durationMinutes,
            int createdAt,
            String notes,
            NavDraftStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.threshold = threshold;
        this.ratio = ratio;
        this.limit = limit;
        this.channel = channel;
        this.batchSize = batchSize;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.notes = notes;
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

    public boolean isPinned() {
        return pinned;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getRatio() {
        return ratio;
    }

    public int getLimit() {
        return limit;
    }

    public String getChannel() {
        return channel;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getNotes() {
        return notes;
    }

    public NavDraftStatus getStatus() {
        return status;
    }

    public void setStatus(NavDraftStatus status) {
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

    public boolean canMoveTo(NavDraftStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == NavDraftStatus.DRAINING || next == NavDraftStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == NavDraftStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(NavDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "nav draft", code);
    }

    public double adjustedValue() {
        return Math.round(ratio * (double) createdAt * 100.0) / 100.0;
    }

    public NavDraft copy() {
        return new NavDraft(
                code,
                label,
                pinned,
                threshold,
                ratio,
                limit,
                channel,
                batchSize,
                durationMinutes,
                createdAt,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
