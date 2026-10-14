package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a submission variance and its current status. */
public final class SubmissionVariance {
    private final String code;
    private final String label;
    private final boolean visible;
    private double ceiling;
    private String costCenter;
    private final double budget;
    private final boolean active;
    private SubmissionVarianceStatus status;

    public SubmissionVariance(
            String code,
            String label,
            boolean visible,
            double ceiling,
            String costCenter,
            double budget,
            boolean active,
            SubmissionVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.ceiling = ceiling;
        this.costCenter = costCenter;
        this.budget = budget;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isActive() {
        return active;
    }

    public SubmissionVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionVarianceStatus status) {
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

    public boolean canMoveTo(SubmissionVarianceStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SubmissionVarianceStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == SubmissionVarianceStatus.REOPENED || next == SubmissionVarianceStatus.ARCHIVED;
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
                return next == SubmissionVarianceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "submission variance", code);
    }

    public double netValue() {
        return Math.round((budget + ceiling) * 100.0) / 100.0;
    }

    public SubmissionVariance copy() {
        return new SubmissionVariance(code, label, visible, ceiling, costCenter, budget, active, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
