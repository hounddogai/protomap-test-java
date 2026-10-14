package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.text.Text;

/** One reconciliation score, with what the planners need to act on it. */
public final class ReconciliationScore {
    private final String code;
    private final String name;
    private String label;
    private int sequence;
    private final boolean pinned;
    private ReconciliationScoreStatus status;

    public ReconciliationScore(
            String code,
            String name,
            String label,
            int sequence,
            boolean pinned,
            ReconciliationScoreStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.sequence = sequence;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ReconciliationScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationScoreStatus status) {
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

    public boolean canMoveTo(ReconciliationScoreStatus next) {
        switch (status) {
            case NEW -> {
                return next == ReconciliationScoreStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ReconciliationScoreStatus.FAILED;
            }
            case DONE -> {
                return next == ReconciliationScoreStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public ReconciliationScore copy() {
        return new ReconciliationScore(code, name, label, sequence, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
