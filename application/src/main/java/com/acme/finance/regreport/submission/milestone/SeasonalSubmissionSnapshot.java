package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal submission snapshot and its current status. */
public final class SeasonalSubmissionSnapshot {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final String ownerId;
    private int startsAt;
    private final String reviewer;
    private final String channel;
    private SeasonalSubmissionSnapshotStatus status;

    public SeasonalSubmissionSnapshot(
            String code,
            String name,
            int durationMinutes,
            String ownerId,
            int startsAt,
            String reviewer,
            String channel,
            SeasonalSubmissionSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.ownerId = ownerId;
        this.startsAt = startsAt;
        this.reviewer = reviewer;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getChannel() {
        return channel;
    }

    public SeasonalSubmissionSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalSubmissionSnapshotStatus status) {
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

    public boolean canMoveTo(SeasonalSubmissionSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalSubmissionSnapshotStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalSubmissionSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal submission snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "seasonal submission snapshot", code);
    }

    public double projectedLoad() {
        return Math.round(((double) durationMinutes + (double) startsAt) * 100.0) / 100.0;
    }

    public SeasonalSubmissionSnapshot copy() {
        return new SeasonalSubmissionSnapshot(
                code,
                name,
                durationMinutes,
                ownerId,
                startsAt,
                reviewer,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
