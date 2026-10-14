package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.text.Text;

/** One legacy fund target, with what the planners need to act on it. */
public final class LegacyFundTarget {
    private String code;
    private String label;
    private final double taxRate;
    private double maximum;
    private final double interestRate;
    private LegacyFundTargetStatus status;

    public LegacyFundTarget(
            String code,
            String label,
            double taxRate,
            double maximum,
            double interestRate,
            LegacyFundTargetStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.maximum = maximum;
        this.interestRate = interestRate;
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

    public double getTaxRate() {
        return taxRate;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public LegacyFundTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyFundTargetStatus status) {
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

    public boolean canMoveTo(LegacyFundTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LegacyFundTargetStatus.DONE || next == LegacyFundTargetStatus.FAILED;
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

    public void moveTo(LegacyFundTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy fund target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy fund target", code);
    }

    public double effectiveVolume() {
        return Math.round((maximum - taxRate) * 100.0) / 100.0;
    }

    public LegacyFundTarget copy() {
        return new LegacyFundTarget(code, label, taxRate, maximum, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
