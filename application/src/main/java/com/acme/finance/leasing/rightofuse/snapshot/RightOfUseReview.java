package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.text.Text;

/** One right of use review, with what the planners need to act on it. */
public final class RightOfUseReview {
    private final String code;
    private String title;
    private String summary;
    private int capacity;
    private final String channel;
    private final int attempts;
    private final String name;
    private final boolean approved;
    private int endsAt;
    private final String region;
    private final double fxRate;
    private RightOfUseReviewStatus status;

    public RightOfUseReview(
            String code,
            String title,
            String summary,
            int capacity,
            String channel,
            int attempts,
            String name,
            boolean approved,
            int endsAt,
            String region,
            double fxRate,
            RightOfUseReviewStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.capacity = capacity;
        this.channel = channel;
        this.attempts = attempts;
        this.name = name;
        this.approved = approved;
        this.endsAt = endsAt;
        this.region = region;
        this.fxRate = fxRate;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getChannel() {
        return channel;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getRegion() {
        return region;
    }

    public double getFxRate() {
        return fxRate;
    }

    public RightOfUseReviewStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseReviewStatus status) {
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

    public boolean canMoveTo(RightOfUseReviewStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RightOfUseReviewStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RightOfUseReviewStatus.REOPENED;
            }
            case REOPENED -> {
                return next == RightOfUseReviewStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedVolume() {
        return Math.round((double) capacity * (double) endsAt * 100.0) / 100.0;
    }

    public RightOfUseReview copy() {
        return new RightOfUseReview(
                code,
                title,
                summary,
                capacity,
                channel,
                attempts,
                name,
                approved,
                endsAt,
                region,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
