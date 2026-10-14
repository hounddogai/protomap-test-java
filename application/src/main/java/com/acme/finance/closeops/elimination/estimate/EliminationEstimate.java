package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a elimination estimate and its current status. */
public final class EliminationEstimate {
    private final String code;
    private String name;
    private int expiresAt;
    private int revision;
    private final boolean active;
    private final boolean approved;
    private final double score;
    private final double ceiling;
    private final int priority;
    private EliminationEstimateStatus status;

    public EliminationEstimate(
            String code,
            String name,
            int expiresAt,
            int revision,
            boolean active,
            boolean approved,
            double score,
            double ceiling,
            int priority,
            EliminationEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.revision = revision;
        this.active = active;
        this.approved = approved;
        this.score = score;
        this.ceiling = ceiling;
        this.priority = priority;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getScore() {
        return score;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getPriority() {
        return priority;
    }

    public EliminationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationEstimateStatus status) {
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

    public boolean canMoveTo(EliminationEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == EliminationEstimateStatus.READY;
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
                return next == EliminationEstimateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(EliminationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) revision - score) * 100.0) / 100.0;
    }

    public EliminationEstimate copy() {
        return new EliminationEstimate(
                code,
                name,
                expiresAt,
                revision,
                active,
                approved,
                score,
                ceiling,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
