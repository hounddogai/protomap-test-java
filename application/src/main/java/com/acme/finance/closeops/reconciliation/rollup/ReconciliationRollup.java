package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.text.Text;

/** One reconciliation rollup, with what the planners need to act on it. */
public final class ReconciliationRollup {
    private final String code;
    private final String label;
    private final String source;
    private final String externalRef;
    private final String segment;
    private int attempts;
    private final String currency;
    private ReconciliationRollupStatus status;

    public ReconciliationRollup(
            String code,
            String label,
            String source,
            String externalRef,
            String segment,
            int attempts,
            String currency,
            ReconciliationRollupStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.externalRef = externalRef;
        this.segment = segment;
        this.attempts = attempts;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSegment() {
        return segment;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getCurrency() {
        return currency;
    }

    public ReconciliationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationRollupStatus status) {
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

    public boolean canMoveTo(ReconciliationRollupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ReconciliationRollupStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ReconciliationRollupStatus.STOPPED;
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

    public void moveTo(ReconciliationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public ReconciliationRollup copy() {
        return new ReconciliationRollup(code, label, source, externalRef, segment, attempts, currency, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
