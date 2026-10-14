package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.text.Text;

/** A sweep batch. Its code is unique within a tenant. */
public final class SweepBatch {
    private final String code;
    private String name;
    private int batchSize;
    private final double weight;
    private final double cost;
    private final String source;
    private int priority;
    private int revision;
    private final double amount;
    private final boolean visible;
    private SweepBatchStatus status;

    public SweepBatch(
            String code,
            String name,
            int batchSize,
            double weight,
            double cost,
            String source,
            int priority,
            int revision,
            double amount,
            boolean visible,
            SweepBatchStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.weight = weight;
        this.cost = cost;
        this.source = source;
        this.priority = priority;
        this.revision = revision;
        this.amount = amount;
        this.visible = visible;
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

    public double getWeight() {
        return weight;
    }

    public double getCost() {
        return cost;
    }

    public String getSource() {
        return source;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isVisible() {
        return visible;
    }

    public SweepBatchStatus getStatus() {
        return status;
    }

    public void setStatus(SweepBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepBatchStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SweepBatchStatus.IN_PROGRESS || next == SweepBatchStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == SweepBatchStatus.COMPLETED || next == SweepBatchStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == SweepBatchStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SweepBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "sweep batch", code);
    }

    public double effectiveVolume() {
        return Math.round((cost + (double) priority) * 100.0) / 100.0;
    }

    public SweepBatch copy() {
        return new SweepBatch(code, name, batchSize, weight, cost, source, priority, revision, amount, visible, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
