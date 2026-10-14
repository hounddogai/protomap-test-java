package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.text.Text;

/** A batched pool slot as the pool team keeps it. */
public final class BatchedPoolSlot {
    private final String code;
    private String label;
    private final boolean archived;
    private final double budget;
    private final String checksum;
    private String name;
    private BatchedPoolSlotStatus status;

    public BatchedPoolSlot(
            String code,
            String label,
            boolean archived,
            double budget,
            String checksum,
            String name,
            BatchedPoolSlotStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.budget = budget;
        this.checksum = checksum;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getBudget() {
        return budget;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BatchedPoolSlotStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPoolSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedPoolSlotStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedPoolSlotStatus.PUBLISHED || next == BatchedPoolSlotStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == BatchedPoolSlotStatus.PUBLISHED || next == BatchedPoolSlotStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedPoolSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched pool slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return budget;
    }

    public BatchedPoolSlot copy() {
        return new BatchedPoolSlot(code, label, archived, budget, checksum, name, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
