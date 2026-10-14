package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a manual amortization claim and its current status. */
public final class ManualAmortizationClaim {
    private final String code;
    private String label;
    private int revision;
    private final String channel;
    private double approvalLimit;
    private double ceiling;
    private final double taxRate;
    private ManualAmortizationClaimStatus status;

    public ManualAmortizationClaim(
            String code,
            String label,
            int revision,
            String channel,
            double approvalLimit,
            double ceiling,
            double taxRate,
            ManualAmortizationClaimStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.channel = channel;
        this.approvalLimit = approvalLimit;
        this.ceiling = ceiling;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getChannel() {
        return channel;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public ManualAmortizationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ManualAmortizationClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualAmortizationClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ManualAmortizationClaimStatus.REJECTED || next == ManualAmortizationClaimStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ManualAmortizationClaimStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ManualAmortizationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual amortization claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual amortization claim", code);
    }

    public double netLoad() {
        return Math.round((double) revision * ceiling * 100.0) / 100.0;
    }

    public ManualAmortizationClaim copy() {
        return new ManualAmortizationClaim(code, label, revision, channel, approvalLimit, ceiling, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
