package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.text.Text;

/** A covenant assignment. Its code is unique within a tenant. */
public final class CovenantAssignment {
    private String code;
    private String label;
    private String summary;
    private final String ledgerCode;
    private final String notes;
    private final double ratio;
    private CovenantAssignmentStatus status;

    public CovenantAssignment(
            String code,
            String label,
            String summary,
            String ledgerCode,
            String notes,
            double ratio,
            CovenantAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.ledgerCode = ledgerCode;
        this.notes = notes;
        this.ratio = ratio;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getNotes() {
        return notes;
    }

    public double getRatio() {
        return ratio;
    }

    public CovenantAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantAssignmentStatus status) {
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

    public boolean canMoveTo(CovenantAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CovenantAssignmentStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CovenantAssignmentStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant assignment", code);
    }

    public double measuredValue() {
        return ratio;
    }

    public CovenantAssignment copy() {
        return new CovenantAssignment(code, label, summary, ledgerCode, notes, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
