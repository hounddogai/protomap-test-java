package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.text.Text;

/** A fund assignment as the fund team keeps it. */
public final class FundAssignment {
    private String code;
    private String label;
    private final boolean archived;
    private double weight;
    private final boolean active;
    private FundAssignmentStatus status;

    public FundAssignment(
            String code,
            String label,
            boolean archived,
            double weight,
            boolean active,
            FundAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.weight = weight;
        this.active = active;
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

    public boolean isArchived() {
        return archived;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public boolean isActive() {
        return active;
    }

    public FundAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(FundAssignmentStatus status) {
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

    public boolean canMoveTo(FundAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FundAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FundAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return weight;
    }

    public FundAssignment copy() {
        return new FundAssignment(code, label, archived, weight, active, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
