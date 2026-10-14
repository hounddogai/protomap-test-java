package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.text.Text;

/** A scheduled consolidation claim as the consolidation team keeps it. */
public final class ScheduledConsolidationClaim {
    private final String code;
    private final String name;
    private final int limit;
    private final int attempts;
    private final double minimum;
    private final String description;
    private final int windowDays;
    private final String entityCode;
    private final String ownerId;
    private final String label;
    private final String counterparty;
    private ScheduledConsolidationClaimStatus status;

    public ScheduledConsolidationClaim(
            String code,
            String name,
            int limit,
            int attempts,
            double minimum,
            String description,
            int windowDays,
            String entityCode,
            String ownerId,
            String label,
            String counterparty,
            ScheduledConsolidationClaimStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.attempts = attempts;
        this.minimum = minimum;
        this.description = description;
        this.windowDays = windowDays;
        this.entityCode = entityCode;
        this.ownerId = ownerId;
        this.label = label;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getDescription() {
        return description;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getLabel() {
        return label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public ScheduledConsolidationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledConsolidationClaimStatus status) {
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

    public boolean canMoveTo(ScheduledConsolidationClaimStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ScheduledConsolidationClaimStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ScheduledConsolidationClaimStatus.DRAINING;
            }
            case DRAINING -> {
                return next == ScheduledConsolidationClaimStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledConsolidationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled consolidation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double netLoad() {
        return Math.round((double) attempts * (double) windowDays * 100.0) / 100.0;
    }

    public ScheduledConsolidationClaim copy() {
        return new ScheduledConsolidationClaim(
                code,
                name,
                limit,
                attempts,
                minimum,
                description,
                windowDays,
                entityCode,
                ownerId,
                label,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
