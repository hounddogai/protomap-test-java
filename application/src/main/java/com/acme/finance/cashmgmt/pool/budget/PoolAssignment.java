package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.text.Text;

/** A pool assignment. Its code is unique within a tenant. */
public final class PoolAssignment {
    private final String code;
    private final String label;
    private final String name;
    private final int tenorDays;
    private final double margin;
    private final String reviewer;
    private final String summary;
    private PoolAssignmentStatus status;

    public PoolAssignment(
            String code,
            String label,
            String name,
            int tenorDays,
            double margin,
            String reviewer,
            String summary,
            PoolAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.tenorDays = tenorDays;
        this.margin = margin;
        this.reviewer = reviewer;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getMargin() {
        return margin;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSummary() {
        return summary;
    }

    public PoolAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PoolAssignmentStatus status) {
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

    public boolean canMoveTo(PoolAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PoolAssignmentStatus.REJECTED || next == PoolAssignmentStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == PoolAssignmentStatus.REJECTED || next == PoolAssignmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PoolAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PoolAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pool assignment", code);
    }

    public double projectedExposure() {
        return Math.round(margin * (double) tenorDays * 100.0) / 100.0;
    }

    public PoolAssignment copy() {
        return new PoolAssignment(code, label, name, tenorDays, margin, reviewer, summary, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
