package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.text.Text;

/** The record of a rolling journal threshold and its current status. */
public final class RollingJournalThreshold {
    private final String code;
    private final String label;
    private final int graceDays;
    private final String source;
    private final String ledgerCode;
    private final double cost;
    private RollingJournalThresholdStatus status;

    public RollingJournalThreshold(
            String code,
            String label,
            int graceDays,
            String source,
            String ledgerCode,
            double cost,
            RollingJournalThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.source = source;
        this.ledgerCode = ledgerCode;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSource() {
        return source;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getCost() {
        return cost;
    }

    public RollingJournalThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(RollingJournalThresholdStatus status) {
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

    public boolean canMoveTo(RollingJournalThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RollingJournalThresholdStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == RollingJournalThresholdStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == RollingJournalThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RollingJournalThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling journal threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "rolling journal threshold", code);
    }

    public double netValue() {
        return Math.round(cost * (double) graceDays * 100.0) / 100.0;
    }

    public RollingJournalThreshold copy() {
        return new RollingJournalThreshold(code, label, graceDays, source, ledgerCode, cost, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
