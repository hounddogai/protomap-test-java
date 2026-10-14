package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.text.Text;

/** The record of a deferral segment and its current status. */
public final class DeferralSegment {
    private final String code;
    private final String name;
    private final double ceiling;
    private int createdAt;
    private int limit;
    private final boolean archived;
    private String reviewer;
    private final int expiresAt;
    private final double rate;
    private DeferralSegmentStatus status;

    public DeferralSegment(
            String code,
            String name,
            double ceiling,
            int createdAt,
            int limit,
            boolean archived,
            String reviewer,
            int expiresAt,
            double rate,
            DeferralSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.createdAt = createdAt;
        this.limit = limit;
        this.archived = archived;
        this.reviewer = reviewer;
        this.expiresAt = expiresAt;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public double getRate() {
        return rate;
    }

    public DeferralSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralSegmentStatus status) {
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

    public boolean canMoveTo(DeferralSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == DeferralSegmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DeferralSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedValue() {
        return Math.round((rate - (double) expiresAt) * 100.0) / 100.0;
    }

    public DeferralSegment copy() {
        return new DeferralSegment(code, name, ceiling, createdAt, limit, archived, reviewer, expiresAt, rate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
