package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.text.Text;

/** A commitment profile. Its code is unique within a tenant. */
public final class CommitmentProfile {
    private final String code;
    private final String name;
    private int startsAt;
    private final int limit;
    private final String reviewer;
    private final String segment;
    private final int windowDays;
    private final String description;
    private CommitmentProfileStatus status;

    public CommitmentProfile(
            String code,
            String name,
            int startsAt,
            int limit,
            String reviewer,
            String segment,
            int windowDays,
            String description,
            CommitmentProfileStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.limit = limit;
        this.reviewer = reviewer;
        this.segment = segment;
        this.windowDays = windowDays;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getLimit() {
        return limit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSegment() {
        return segment;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getDescription() {
        return description;
    }

    public CommitmentProfileStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentProfileStatus status) {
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

    public boolean canMoveTo(CommitmentProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CommitmentProfileStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == CommitmentProfileStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == CommitmentProfileStatus.SUSPENDED || next == CommitmentProfileStatus.CLOSED;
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

    public void moveTo(CommitmentProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveLoad() {
        return Math.round(((double) windowDays - (double) startsAt) * 100.0) / 100.0;
    }

    public CommitmentProfile copy() {
        return new CommitmentProfile(code, name, startsAt, limit, reviewer, segment, windowDays, description, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
