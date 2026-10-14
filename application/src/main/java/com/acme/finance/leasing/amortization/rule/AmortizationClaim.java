package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.text.Text;

/** A amortization claim as the amortization team keeps it. */
public final class AmortizationClaim {
    private String code;
    private String label;
    private final double score;
    private int tenorDays;
    private final double threshold;
    private final String ledgerCode;
    private final double rate;
    private final double interestRate;
    private final int sequence;
    private final double weight;
    private AmortizationClaimStatus status;

    public AmortizationClaim(
            String code,
            String label,
            double score,
            int tenorDays,
            double threshold,
            String ledgerCode,
            double rate,
            double interestRate,
            int sequence,
            double weight,
            AmortizationClaimStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.tenorDays = tenorDays;
        this.threshold = threshold;
        this.ledgerCode = ledgerCode;
        this.rate = rate;
        this.interestRate = interestRate;
        this.sequence = sequence;
        this.weight = weight;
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

    public double getScore() {
        return score;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getRate() {
        return rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public double getWeight() {
        return weight;
    }

    public AmortizationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationClaimStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AmortizationClaimStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == AmortizationClaimStatus.PUBLISHED || next == AmortizationClaimStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netLoad() {
        return Math.round((double) tenorDays * weight * 100.0) / 100.0;
    }

    public AmortizationClaim copy() {
        return new AmortizationClaim(
                code,
                label,
                score,
                tenorDays,
                threshold,
                ledgerCode,
                rate,
                interestRate,
                sequence,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
