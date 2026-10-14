package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.text.Text;

/** The record of a right of use estimate and its current status. */
public final class RightOfUseEstimate {
    private final String code;
    private String title;
    private int revision;
    private final String reviewer;
    private String timezone;
    private final double threshold;
    private final int batchSize;
    private final boolean pinned;
    private final String notes;
    private final String summary;
    private RightOfUseEstimateStatus status;

    public RightOfUseEstimate(
            String code,
            String title,
            int revision,
            String reviewer,
            String timezone,
            double threshold,
            int batchSize,
            boolean pinned,
            String notes,
            String summary,
            RightOfUseEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.reviewer = reviewer;
        this.timezone = timezone;
        this.threshold = threshold;
        this.batchSize = batchSize;
        this.pinned = pinned;
        this.notes = notes;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getNotes() {
        return notes;
    }

    public String getSummary() {
        return summary;
    }

    public RightOfUseEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedExposure() {
        return Math.round(((double) revision - (double) batchSize) * 100.0) / 100.0;
    }

    public RightOfUseEstimate copy() {
        return new RightOfUseEstimate(
                code,
                title,
                revision,
                reviewer,
                timezone,
                threshold,
                batchSize,
                pinned,
                notes,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
