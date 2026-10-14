package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.text.Text;

/** A pending fund assignment. Its code is unique within a tenant. */
public final class PendingFundAssignment {
    private String code;
    private String label;
    private int createdAt;
    private final int sequence;
    private String notes;
    private final int endsAt;
    private PendingFundAssignmentStatus status;

    public PendingFundAssignment(
            String code,
            String label,
            int createdAt,
            int sequence,
            String notes,
            int endsAt,
            PendingFundAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.sequence = sequence;
        this.notes = notes;
        this.endsAt = endsAt;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getSequence() {
        return sequence;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public PendingFundAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PendingFundAssignmentStatus status) {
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

    public boolean canMoveTo(PendingFundAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PendingFundAssignmentStatus.DONE || next == PendingFundAssignmentStatus.FAILED;
            }
            case DONE -> {
                return next == PendingFundAssignmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PendingFundAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending fund assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedValue() {
        return Math.round(((double) endsAt + (double) createdAt) * 100.0) / 100.0;
    }

    public PendingFundAssignment copy() {
        return new PendingFundAssignment(code, label, createdAt, sequence, notes, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
