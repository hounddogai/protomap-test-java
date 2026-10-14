package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a plan version group and its current status. */
public final class PlanVersionGroup {
    private String code;
    private final String label;
    private final double score;
    private double principal;
    private final String notes;
    private final double interestRate;
    private double ratio;
    private PlanVersionGroupStatus status;

    public PlanVersionGroup(
            String code,
            String label,
            double score,
            double principal,
            String notes,
            double interestRate,
            double ratio,
            PlanVersionGroupStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.principal = principal;
        this.notes = notes;
        this.interestRate = interestRate;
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

    public double getScore() {
        return score;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getNotes() {
        return notes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public PlanVersionGroupStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionGroupStatus status) {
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

    public boolean canMoveTo(PlanVersionGroupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PlanVersionGroupStatus.REOPENED || next == PlanVersionGroupStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PlanVersionGroupStatus.REOPENED || next == PlanVersionGroupStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PlanVersionGroupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round(principal * ratio * 100.0) / 100.0;
    }

    public PlanVersionGroup copy() {
        return new PlanVersionGroup(code, label, score, principal, notes, interestRate, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
