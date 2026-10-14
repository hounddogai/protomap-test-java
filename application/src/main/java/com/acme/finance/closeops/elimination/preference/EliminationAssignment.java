package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.text.Text;

/** A elimination assignment. Its code is unique within a tenant. */
public final class EliminationAssignment {
    private String code;
    private String title;
    private final boolean pinned;
    private final double maximum;
    private String label;
    private EliminationAssignmentStatus status;

    public EliminationAssignment(
            String code,
            String title,
            boolean pinned,
            double maximum,
            String label,
            EliminationAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.maximum = maximum;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public EliminationAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationAssignmentStatus status) {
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

    public boolean canMoveTo(EliminationAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == EliminationAssignmentStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == EliminationAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(EliminationAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return maximum;
    }

    public EliminationAssignment copy() {
        return new EliminationAssignment(code, title, pinned, maximum, label, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
