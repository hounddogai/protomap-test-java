package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.text.Text;

/** A amortization assignment as the amortization team keeps it. */
public final class AmortizationAssignment {
    private String code;
    private final String label;
    private String reviewer;
    private double approvalLimit;
    private final String timezone;
    private final double ceiling;
    private AmortizationAssignmentStatus status;

    public AmortizationAssignment(
            String code,
            String label,
            String reviewer,
            double approvalLimit,
            String timezone,
            double ceiling,
            AmortizationAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.approvalLimit = approvalLimit;
        this.timezone = timezone;
        this.ceiling = ceiling;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public AmortizationAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationAssignmentStatus status) {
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

    public boolean canMoveTo(AmortizationAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AmortizationAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveValue() {
        return Math.round((ceiling - approvalLimit) * 100.0) / 100.0;
    }

    public AmortizationAssignment copy() {
        return new AmortizationAssignment(code, label, reviewer, approvalLimit, timezone, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
