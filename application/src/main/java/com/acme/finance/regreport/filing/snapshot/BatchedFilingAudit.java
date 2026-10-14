package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.text.Text;

/** A batched filing audit. Its code is unique within a tenant. */
public final class BatchedFilingAudit {
    private final String code;
    private final String name;
    private final String unit;
    private final String channel;
    private final String notes;
    private final String description;
    private final int graceDays;
    private int revision;
    private final String currency;
    private final int batchSize;
    private final boolean active;
    private BatchedFilingAuditStatus status;

    public BatchedFilingAudit(
            String code,
            String name,
            String unit,
            String channel,
            String notes,
            String description,
            int graceDays,
            int revision,
            String currency,
            int batchSize,
            boolean active,
            BatchedFilingAuditStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.channel = channel;
        this.notes = notes;
        this.description = description;
        this.graceDays = graceDays;
        this.revision = revision;
        this.currency = currency;
        this.batchSize = batchSize;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public String getChannel() {
        return channel;
    }

    public String getNotes() {
        return notes;
    }

    public String getDescription() {
        return description;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCurrency() {
        return currency;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isActive() {
        return active;
    }

    public BatchedFilingAuditStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedFilingAuditStatus status) {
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

    public boolean canMoveTo(BatchedFilingAuditStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedFilingAuditStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == BatchedFilingAuditStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == BatchedFilingAuditStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedFilingAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched filing audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "batched filing audit", code);
    }

    public double effectiveValue() {
        return Math.round(((double) revision + (double) batchSize) * 100.0) / 100.0;
    }

    public BatchedFilingAudit copy() {
        return new BatchedFilingAudit(
                code,
                name,
                unit,
                channel,
                notes,
                description,
                graceDays,
                revision,
                currency,
                batchSize,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
