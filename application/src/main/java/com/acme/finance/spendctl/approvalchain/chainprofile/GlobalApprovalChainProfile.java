package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.text.Text;

/** One global approval chain profile, with what the planners need to act on it. */
public final class GlobalApprovalChainProfile {
    private String code;
    private final String title;
    private int sequence;
    private double taxRate;
    private double minimum;
    private GlobalApprovalChainProfileStatus status;

    public GlobalApprovalChainProfile(
            String code,
            String title,
            int sequence,
            double taxRate,
            double minimum,
            GlobalApprovalChainProfileStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.taxRate = taxRate;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public GlobalApprovalChainProfileStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalApprovalChainProfileStatus status) {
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

    public boolean canMoveTo(GlobalApprovalChainProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalApprovalChainProfileStatus.ACTIVE;
            }
            case PENDING -> {
                return next == GlobalApprovalChainProfileStatus.ACTIVE || next == GlobalApprovalChainProfileStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == GlobalApprovalChainProfileStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(GlobalApprovalChainProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global approval chain profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round(taxRate * (double) sequence * 100.0) / 100.0;
    }

    public GlobalApprovalChainProfile copy() {
        return new GlobalApprovalChainProfile(code, title, sequence, taxRate, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
