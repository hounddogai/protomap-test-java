package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.text.Text;

/** A reconciliation group as the reconciliation team keeps it. */
public final class ReconciliationGroup {
    private String code;
    private String label;
    private final int retries;
    private int sequence;
    private int limit;
    private final boolean pinned;
    private final String unit;
    private String fiscalPeriod;
    private ReconciliationGroupStatus status;

    public ReconciliationGroup(
            String code,
            String label,
            int retries,
            int sequence,
            int limit,
            boolean pinned,
            String unit,
            String fiscalPeriod,
            ReconciliationGroupStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.sequence = sequence;
        this.limit = limit;
        this.pinned = pinned;
        this.unit = unit;
        this.fiscalPeriod = fiscalPeriod;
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

    public int getRetries() {
        return retries;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getUnit() {
        return unit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public ReconciliationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationGroupStatus status) {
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

    public boolean canMoveTo(ReconciliationGroupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ReconciliationGroupStatus.STOPPED;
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
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedValue() {
        return Math.round(((double) sequence + (double) limit) * 100.0) / 100.0;
    }

    public ReconciliationGroup copy() {
        return new ReconciliationGroup(code, label, retries, sequence, limit, pinned, unit, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
