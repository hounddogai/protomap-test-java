package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;

/** One batched consolidation snapshot, with what the planners need to act on it. */
public final class BatchedConsolidationSnapshot {
    private String code;
    private String label;
    private final double cost;
    private final double maximum;
    private final String counterparty;
    private final double margin;
    private int capacity;
    private String source;
    private final String notes;
    private final double interestRate;
    private final String summary;
    private BatchedConsolidationSnapshotStatus status;

    public BatchedConsolidationSnapshot(
            String code,
            String label,
            double cost,
            double maximum,
            String counterparty,
            double margin,
            int capacity,
            String source,
            String notes,
            double interestRate,
            String summary,
            BatchedConsolidationSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.maximum = maximum;
        this.counterparty = counterparty;
        this.margin = margin;
        this.capacity = capacity;
        this.source = source;
        this.notes = notes;
        this.interestRate = interestRate;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getCost() {
        return cost;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getMargin() {
        return margin;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getNotes() {
        return notes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public BatchedConsolidationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedConsolidationSnapshotStatus status) {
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

    public boolean canMoveTo(BatchedConsolidationSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == BatchedConsolidationSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BatchedConsolidationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched consolidation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched consolidation snapshot", code);
    }

    public double netLoad() {
        return Math.round((cost - interestRate) * 100.0) / 100.0;
    }

    public BatchedConsolidationSnapshot copy() {
        return new BatchedConsolidationSnapshot(
                code,
                label,
                cost,
                maximum,
                counterparty,
                margin,
                capacity,
                source,
                notes,
                interestRate,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
