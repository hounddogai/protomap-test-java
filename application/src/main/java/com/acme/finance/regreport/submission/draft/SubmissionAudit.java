package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.text.Text;

/** One submission audit, with what the planners need to act on it. */
public final class SubmissionAudit {
    private final String code;
    private final String label;
    private final String unit;
    private final double interestRate;
    private final double cost;
    private SubmissionAuditStatus status;

    public SubmissionAudit(
            String code,
            String label,
            String unit,
            double interestRate,
            double cost,
            SubmissionAuditStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.interestRate = interestRate;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getCost() {
        return cost;
    }

    public SubmissionAuditStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionAuditStatus status) {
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

    public boolean canMoveTo(SubmissionAuditStatus next) {
        switch (status) {
            case NEW -> {
                return next == SubmissionAuditStatus.DONE;
            }
            case QUEUED -> {
                return next == SubmissionAuditStatus.DONE || next == SubmissionAuditStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round(cost * interestRate * 100.0) / 100.0;
    }

    public SubmissionAudit copy() {
        return new SubmissionAudit(code, label, unit, interestRate, cost, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
