package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.text.Text;

/** A nexus variance as the nexus team keeps it. */
public final class NexusVariance {
    private final String code;
    private final String name;
    private final int batchSize;
    private final String title;
    private final String notes;
    private NexusVarianceStatus status;

    public NexusVariance(
            String code,
            String name,
            int batchSize,
            String title,
            String notes,
            NexusVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.title = title;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public NexusVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(NexusVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NexusVarianceStatus.REVOKED || next == NexusVarianceStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == NexusVarianceStatus.REVOKED || next == NexusVarianceStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == NexusVarianceStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NexusVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "nexus variance", code);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public NexusVariance copy() {
        return new NexusVariance(code, name, batchSize, title, notes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
