package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.text.Text;

/** The record of a primary statutory return variance and its current status. */
public final class PrimaryStatutoryReturnVariance {
    private final String code;
    private final String label;
    private final double threshold;
    private final int sequence;
    private final double weight;
    private String ledgerCode;
    private double margin;
    private PrimaryStatutoryReturnVarianceStatus status;

    public PrimaryStatutoryReturnVariance(
            String code,
            String label,
            double threshold,
            int sequence,
            double weight,
            String ledgerCode,
            double margin,
            PrimaryStatutoryReturnVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.sequence = sequence;
        this.weight = weight;
        this.ledgerCode = ledgerCode;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getSequence() {
        return sequence;
    }

    public double getWeight() {
        return weight;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public PrimaryStatutoryReturnVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryStatutoryReturnVarianceStatus status) {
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

    public boolean canMoveTo(PrimaryStatutoryReturnVarianceStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimaryStatutoryReturnVarianceStatus.READY || next == PrimaryStatutoryReturnVarianceStatus.DRAINING;
            }
            case WARMING -> {
                return next == PrimaryStatutoryReturnVarianceStatus.READY || next == PrimaryStatutoryReturnVarianceStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PrimaryStatutoryReturnVarianceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryStatutoryReturnVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary statutory return variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) sequence - margin) * 100.0) / 100.0;
    }

    public PrimaryStatutoryReturnVariance copy() {
        return new PrimaryStatutoryReturnVariance(code, label, threshold, sequence, weight, ledgerCode, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
