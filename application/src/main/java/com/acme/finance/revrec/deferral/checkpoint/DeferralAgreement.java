package com.acme.finance.revrec.deferral.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a deferral agreement and its current status. */
public final class DeferralAgreement {
    private String code;
    private final String name;
    private final String segment;
    private int attempts;
    private final double approvalLimit;
    private final int limit;
    private final double cost;
    private final double weight;
    private String label;
    private DeferralAgreementStatus status;

    public DeferralAgreement(
            String code,
            String name,
            String segment,
            int attempts,
            double approvalLimit,
            int limit,
            double cost,
            double weight,
            String label,
            DeferralAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.attempts = attempts;
        this.approvalLimit = approvalLimit;
        this.limit = limit;
        this.cost = cost;
        this.weight = weight;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getLimit() {
        return limit;
    }

    public double getCost() {
        return cost;
    }

    public double getWeight() {
        return weight;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public DeferralAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralAgreementStatus status) {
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

    public boolean canMoveTo(DeferralAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == DeferralAgreementStatus.READY || next == DeferralAgreementStatus.DRAINING;
            }
            case READY -> {
                return next == DeferralAgreementStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DeferralAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round(approvalLimit * cost * 100.0) / 100.0;
    }

    public DeferralAgreement copy() {
        return new DeferralAgreement(code, name, segment, attempts, approvalLimit, limit, cost, weight, label, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
