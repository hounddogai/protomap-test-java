package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.text.Text;

/** The record of a weighted amortization override and its current status. */
public final class WeightedAmortizationOverride {
    private final String code;
    private final String label;
    private final String glAccount;
    private int revision;
    private final double interestRate;
    private WeightedAmortizationOverrideStatus status;

    public WeightedAmortizationOverride(
            String code,
            String label,
            String glAccount,
            int revision,
            double interestRate,
            WeightedAmortizationOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.revision = revision;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public WeightedAmortizationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAmortizationOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedAmortizationOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                return next == WeightedAmortizationOverrideStatus.READY;
            }
            case WARMING -> {
                return next == WeightedAmortizationOverrideStatus.STOPPED;
            }
            case READY -> {
                return next == WeightedAmortizationOverrideStatus.STOPPED;
            }
            case DRAINING -> {
                return next == WeightedAmortizationOverrideStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(WeightedAmortizationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted amortization override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round(interestRate * (double) revision * 100.0) / 100.0;
    }

    public WeightedAmortizationOverride copy() {
        return new WeightedAmortizationOverride(code, label, glAccount, revision, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
