package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.kit.text.Text;

/** One capped consolidation record, with what the planners need to act on it. */
public final class CappedConsolidationRecord {
    private final String code;
    private final String label;
    private final int attempts;
    private final String notes;
    private final double ratio;
    private final String locale;
    private CappedConsolidationRecordStatus status;

    public CappedConsolidationRecord(
            String code,
            String label,
            int attempts,
            String notes,
            double ratio,
            String locale,
            CappedConsolidationRecordStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.notes = notes;
        this.ratio = ratio;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getNotes() {
        return notes;
    }

    public double getRatio() {
        return ratio;
    }

    public String getLocale() {
        return locale;
    }

    public CappedConsolidationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(CappedConsolidationRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedConsolidationRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == CappedConsolidationRecordStatus.REJECTED || next == CappedConsolidationRecordStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedConsolidationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped consolidation record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netLoad() {
        return Math.round(((double) attempts - ratio) * 100.0) / 100.0;
    }

    public CappedConsolidationRecord copy() {
        return new CappedConsolidationRecord(code, label, attempts, notes, ratio, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
