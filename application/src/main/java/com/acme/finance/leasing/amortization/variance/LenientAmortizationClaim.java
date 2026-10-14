package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.text.Text;

/** A lenient amortization claim as the amortization team keeps it. */
public final class LenientAmortizationClaim {
    private String code;
    private final String label;
    private final String externalRef;
    private double fxRate;
    private int revision;
    private String notes;
    private final double maximum;
    private final int limit;
    private LenientAmortizationClaimStatus status;

    public LenientAmortizationClaim(
            String code,
            String label,
            String externalRef,
            double fxRate,
            int revision,
            String notes,
            double maximum,
            int limit,
            LenientAmortizationClaimStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.fxRate = fxRate;
        this.revision = revision;
        this.notes = notes;
        this.maximum = maximum;
        this.limit = limit;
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

    public String getExternalRef() {
        return externalRef;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getLimit() {
        return limit;
    }

    public LenientAmortizationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(LenientAmortizationClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientAmortizationClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == LenientAmortizationClaimStatus.ACTIVE || next == LenientAmortizationClaimStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LenientAmortizationClaimStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LenientAmortizationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient amortization claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) limit + maximum) * 100.0) / 100.0;
    }

    public LenientAmortizationClaim copy() {
        return new LenientAmortizationClaim(code, label, externalRef, fxRate, revision, notes, maximum, limit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
