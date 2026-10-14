package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.text.Text;

/** One validation policy, with what the planners need to act on it. */
public final class ValidationPolicy {
    private final String code;
    private final String label;
    private final String ledgerCode;
    private final String fiscalPeriod;
    private int endsAt;
    private final double approvalLimit;
    private final int sequence;
    private final String country;
    private final boolean visible;
    private ValidationPolicyStatus status;

    public ValidationPolicy(
            String code,
            String label,
            String ledgerCode,
            String fiscalPeriod,
            int endsAt,
            double approvalLimit,
            int sequence,
            String country,
            boolean visible,
            ValidationPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.fiscalPeriod = fiscalPeriod;
        this.endsAt = endsAt;
        this.approvalLimit = approvalLimit;
        this.sequence = sequence;
        this.country = country;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCountry() {
        return country;
    }

    public boolean isVisible() {
        return visible;
    }

    public ValidationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationPolicyStatus status) {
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

    public boolean canMoveTo(ValidationPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationPolicyStatus.APPROVED;
            }
            case APPROVED -> {
                return next == ValidationPolicyStatus.REJECTED || next == ValidationPolicyStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ValidationPolicyStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ValidationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedTotal() {
        return Math.round((double) sequence * (double) endsAt * 100.0) / 100.0;
    }

    public ValidationPolicy copy() {
        return new ValidationPolicy(
                code,
                label,
                ledgerCode,
                fiscalPeriod,
                endsAt,
                approvalLimit,
                sequence,
                country,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
