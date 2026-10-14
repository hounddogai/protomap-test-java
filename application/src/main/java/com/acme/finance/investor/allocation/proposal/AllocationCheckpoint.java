package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.text.Text;

/** A allocation checkpoint as the allocation team keeps it. */
public final class AllocationCheckpoint {
    private final String code;
    private final String name;
    private final String ledgerCode;
    private final int graceDays;
    private final int batchSize;
    private final double weight;
    private final boolean visible;
    private final String region;
    private final String title;
    private final int priority;
    private final String currency;
    private AllocationCheckpointStatus status;

    public AllocationCheckpoint(
            String code,
            String name,
            String ledgerCode,
            int graceDays,
            int batchSize,
            double weight,
            boolean visible,
            String region,
            String title,
            int priority,
            String currency,
            AllocationCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.graceDays = graceDays;
        this.batchSize = batchSize;
        this.weight = weight;
        this.visible = visible;
        this.region = region;
        this.title = title;
        this.priority = priority;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getRegion() {
        return region;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public String getCurrency() {
        return currency;
    }

    public AllocationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationCheckpointStatus status) {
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

    public boolean canMoveTo(AllocationCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AllocationCheckpointStatus.IN_REVIEW || next == AllocationCheckpointStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == AllocationCheckpointStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == AllocationCheckpointStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == AllocationCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AllocationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "allocation checkpoint", code);
    }

    public double effectiveValue() {
        return Math.round(((double) batchSize - weight) * 100.0) / 100.0;
    }

    public AllocationCheckpoint copy() {
        return new AllocationCheckpoint(
                code,
                name,
                ledgerCode,
                graceDays,
                batchSize,
                weight,
                visible,
                region,
                title,
                priority,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
