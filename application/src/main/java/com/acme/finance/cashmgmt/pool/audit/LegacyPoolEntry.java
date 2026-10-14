package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.text.Text;

/** A legacy pool entry as the pool team keeps it. */
public final class LegacyPoolEntry {
    private final String code;
    private String label;
    private final String description;
    private final boolean archived;
    private String ledgerCode;
    private int durationMinutes;
    private LegacyPoolEntryStatus status;

    public LegacyPoolEntry(
            String code,
            String label,
            String description,
            boolean archived,
            String ledgerCode,
            int durationMinutes,
            LegacyPoolEntryStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.archived = archived;
        this.ledgerCode = ledgerCode;
        this.durationMinutes = durationMinutes;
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

    public String getDescription() {
        return description;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public LegacyPoolEntryStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPoolEntryStatus status) {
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

    public boolean canMoveTo(LegacyPoolEntryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LegacyPoolEntryStatus.RUNNING;
            }
            case RUNNING -> {
                return next == LegacyPoolEntryStatus.DONE || next == LegacyPoolEntryStatus.FAILED;
            }
            case DONE -> {
                return next == LegacyPoolEntryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyPoolEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy pool entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public LegacyPoolEntry copy() {
        return new LegacyPoolEntry(code, label, description, archived, ledgerCode, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
