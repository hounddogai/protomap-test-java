package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a performance obligation milestone and its current status. */
public final class PerformanceObligationMilestone {
    private final String code;
    private final String name;
    private final String title;
    private int expiresAt;
    private final String ownerId;
    private final String source;
    private PerformanceObligationMilestoneStatus status;

    public PerformanceObligationMilestone(
            String code,
            String name,
            String title,
            int expiresAt,
            String ownerId,
            String source,
            PerformanceObligationMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.expiresAt = expiresAt;
        this.ownerId = ownerId;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSource() {
        return source;
    }

    public PerformanceObligationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationMilestoneStatus status) {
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

    public boolean canMoveTo(PerformanceObligationMilestoneStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PerformanceObligationMilestoneStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == PerformanceObligationMilestoneStatus.REJECTED;
            }
            case REJECTED -> {
                return next == PerformanceObligationMilestoneStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public PerformanceObligationMilestone copy() {
        return new PerformanceObligationMilestone(code, name, title, expiresAt, ownerId, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
