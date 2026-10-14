package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.text.Text;

/** The record of a bank statement estimate and its current status. */
public final class BankStatementEstimate {
    private String code;
    private String label;
    private final double ceiling;
    private double margin;
    private double minimum;
    private BankStatementEstimateStatus status;

    public BankStatementEstimate(
            String code,
            String label,
            double ceiling,
            double margin,
            double minimum,
            BankStatementEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.margin = margin;
        this.minimum = minimum;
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

    public double getCeiling() {
        return ceiling;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public BankStatementEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementEstimateStatus status) {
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

    public boolean canMoveTo(BankStatementEstimateStatus next) {
        switch (status) {
            case NEW -> {
                return next == BankStatementEstimateStatus.QUEUED;
            }
            case QUEUED -> {
                return next == BankStatementEstimateStatus.FAILED;
            }
            case RUNNING -> {
                return next == BankStatementEstimateStatus.DONE;
            }
            case DONE -> {
                return next == BankStatementEstimateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round((ceiling - margin) * 100.0) / 100.0;
    }

    public BankStatementEstimate copy() {
        return new BankStatementEstimate(code, label, ceiling, margin, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
