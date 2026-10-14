package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.text.Text;

/** A batched right of use tier as the right of use team keeps it. */
public final class BatchedRightOfUseTier {
    private final String code;
    private final String name;
    private final double rate;
    private final boolean active;
    private final int capacity;
    private final String source;
    private final int priority;
    private int updatedAt;
    private final String segment;
    private final String unit;
    private final double budget;
    private BatchedRightOfUseTierStatus status;

    public BatchedRightOfUseTier(
            String code,
            String name,
            double rate,
            boolean active,
            int capacity,
            String source,
            int priority,
            int updatedAt,
            String segment,
            String unit,
            double budget,
            BatchedRightOfUseTierStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.active = active;
        this.capacity = capacity;
        this.source = source;
        this.priority = priority;
        this.updatedAt = updatedAt;
        this.segment = segment;
        this.unit = unit;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public boolean isActive() {
        return active;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSource() {
        return source;
    }

    public int getPriority() {
        return priority;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSegment() {
        return segment;
    }

    public String getUnit() {
        return unit;
    }

    public double getBudget() {
        return budget;
    }

    public BatchedRightOfUseTierStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedRightOfUseTierStatus status) {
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

    public boolean canMoveTo(BatchedRightOfUseTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == BatchedRightOfUseTierStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedRightOfUseTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched right of use tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) updatedAt - (double) capacity) * 100.0) / 100.0;
    }

    public BatchedRightOfUseTier copy() {
        return new BatchedRightOfUseTier(
                code,
                name,
                rate,
                active,
                capacity,
                source,
                priority,
                updatedAt,
                segment,
                unit,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
