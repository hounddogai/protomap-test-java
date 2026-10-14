package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.text.Text;

/** One remeasurement policy, with what the planners need to act on it. */
public final class RemeasurementPolicy {
    private final String code;
    private final String title;
    private final int priority;
    private final double approvalLimit;
    private final boolean archived;
    private int createdAt;
    private final double ceiling;
    private RemeasurementPolicyStatus status;

    public RemeasurementPolicy(
            String code,
            String title,
            int priority,
            double approvalLimit,
            boolean archived,
            int createdAt,
            double ceiling,
            RemeasurementPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.approvalLimit = approvalLimit;
        this.archived = archived;
        this.createdAt = createdAt;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public RemeasurementPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementPolicyStatus status) {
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

    public boolean canMoveTo(RemeasurementPolicyStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RemeasurementPolicyStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == RemeasurementPolicyStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round((ceiling - approvalLimit) * 100.0) / 100.0;
    }

    public RemeasurementPolicy copy() {
        return new RemeasurementPolicy(code, title, priority, approvalLimit, archived, createdAt, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
