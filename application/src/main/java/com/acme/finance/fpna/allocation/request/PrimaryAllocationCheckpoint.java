package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.text.Text;

/** The record of a primary allocation checkpoint and its current status. */
public final class PrimaryAllocationCheckpoint {
    private final String code;
    private final String name;
    private final boolean archived;
    private final double threshold;
    private final double amount;
    private final String currency;
    private final String externalRef;
    private PrimaryAllocationCheckpointStatus status;

    public PrimaryAllocationCheckpoint(
            String code,
            String name,
            boolean archived,
            double threshold,
            double amount,
            String currency,
            String externalRef,
            PrimaryAllocationCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.threshold = threshold;
        this.amount = amount;
        this.currency = currency;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PrimaryAllocationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAllocationCheckpointStatus status) {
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

    public boolean canMoveTo(PrimaryAllocationCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PrimaryAllocationCheckpointStatus.PUBLISHED;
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

    public void moveTo(PrimaryAllocationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary allocation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "primary allocation checkpoint", code);
    }

    public double effectiveLoad() {
        return Math.round((threshold + amount) * 100.0) / 100.0;
    }

    public PrimaryAllocationCheckpoint copy() {
        return new PrimaryAllocationCheckpoint(code, name, archived, threshold, amount, currency, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
