package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.text.Text;

/** The record of a batched performance obligation cycle and its current status. */
public final class BatchedPerformanceObligationCycle {
    private final String code;
    private final String name;
    private final String description;
    private final boolean active;
    private final double score;
    private final String locale;
    private final boolean pinned;
    private final String ownerId;
    private final double margin;
    private BatchedPerformanceObligationCycleStatus status;

    public BatchedPerformanceObligationCycle(
            String code,
            String name,
            String description,
            boolean active,
            double score,
            String locale,
            boolean pinned,
            String ownerId,
            double margin,
            BatchedPerformanceObligationCycleStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.active = active;
        this.score = score;
        this.locale = locale;
        this.pinned = pinned;
        this.ownerId = ownerId;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isActive() {
        return active;
    }

    public double getScore() {
        return score;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMargin() {
        return margin;
    }

    public BatchedPerformanceObligationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPerformanceObligationCycleStatus status) {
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

    public boolean canMoveTo(BatchedPerformanceObligationCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == BatchedPerformanceObligationCycleStatus.EXPIRED;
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

    public void moveTo(BatchedPerformanceObligationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched performance obligation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round((score + margin) * 100.0) / 100.0;
    }

    public BatchedPerformanceObligationCycle copy() {
        return new BatchedPerformanceObligationCycle(
                code,
                name,
                description,
                active,
                score,
                locale,
                pinned,
                ownerId,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
