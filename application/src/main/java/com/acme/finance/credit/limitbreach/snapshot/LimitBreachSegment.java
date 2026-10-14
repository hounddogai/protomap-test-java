package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.text.Text;

/** The record of a limit breach segment and its current status. */
public final class LimitBreachSegment {
    private final String code;
    private String name;
    private int batchSize;
    private int tenorDays;
    private String reviewer;
    private LimitBreachSegmentStatus status;

    public LimitBreachSegment(
            String code,
            String name,
            int batchSize,
            int tenorDays,
            String reviewer,
            LimitBreachSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.tenorDays = tenorDays;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public LimitBreachSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachSegmentStatus status) {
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

    public boolean canMoveTo(LimitBreachSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == LimitBreachSegmentStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LimitBreachSegmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round((double) batchSize * (double) tenorDays * 100.0) / 100.0;
    }

    public LimitBreachSegment copy() {
        return new LimitBreachSegment(code, name, batchSize, tenorDays, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
