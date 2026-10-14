package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.text.Text;

/** One lease batch, with what the planners need to act on it. */
public final class LeaseBatch {
    private final String code;
    private final String name;
    private final int tenorDays;
    private int revision;
    private final boolean approved;
    private int createdAt;
    private final double cost;
    private final double floorValue;
    private final int attempts;
    private final String segment;
    private LeaseBatchStatus status;

    public LeaseBatch(
            String code,
            String name,
            int tenorDays,
            int revision,
            boolean approved,
            int createdAt,
            double cost,
            double floorValue,
            int attempts,
            String segment,
            LeaseBatchStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.revision = revision;
        this.approved = approved;
        this.createdAt = createdAt;
        this.cost = cost;
        this.floorValue = floorValue;
        this.attempts = attempts;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCost() {
        return cost;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getSegment() {
        return segment;
    }

    public LeaseBatchStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseBatchStatus next) {
        switch (status) {
            case NEW -> {
                return next == LeaseBatchStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LeaseBatchStatus.DONE || next == LeaseBatchStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LeaseBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedTotal() {
        return Math.round(cost * (double) revision * 100.0) / 100.0;
    }

    public LeaseBatch copy() {
        return new LeaseBatch(
                code,
                name,
                tenorDays,
                revision,
                approved,
                createdAt,
                cost,
                floorValue,
                attempts,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
