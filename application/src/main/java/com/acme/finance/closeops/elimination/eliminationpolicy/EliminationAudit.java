package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.text.Text;

/** The record of a elimination audit and its current status. */
public final class EliminationAudit {
    private String code;
    private String label;
    private final double minimum;
    private int sequence;
    private int capacity;
    private final boolean active;
    private final double score;
    private EliminationAuditStatus status;

    public EliminationAudit(
            String code,
            String label,
            double minimum,
            int sequence,
            int capacity,
            boolean active,
            double score,
            EliminationAuditStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.sequence = sequence;
        this.capacity = capacity;
        this.active = active;
        this.score = score;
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

    public double getMinimum() {
        return minimum;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isActive() {
        return active;
    }

    public double getScore() {
        return score;
    }

    public EliminationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationAuditStatus status) {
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

    public boolean canMoveTo(EliminationAuditStatus next) {
        switch (status) {
            case OPEN -> {
                return next == EliminationAuditStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == EliminationAuditStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == EliminationAuditStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(EliminationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedValue() {
        return Math.round(((double) sequence + (double) capacity) * 100.0) / 100.0;
    }

    public EliminationAudit copy() {
        return new EliminationAudit(code, label, minimum, sequence, capacity, active, score, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
