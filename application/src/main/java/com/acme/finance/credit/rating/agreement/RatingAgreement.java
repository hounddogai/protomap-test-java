package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.text.Text;

/** A rating agreement. Its code is unique within a tenant. */
public final class RatingAgreement {
    private final String code;
    private String name;
    private String ledgerCode;
    private final double approvalLimit;
    private final double cost;
    private final String segment;
    private RatingAgreementStatus status;

    public RatingAgreement(
            String code,
            String name,
            String ledgerCode,
            double approvalLimit,
            double cost,
            String segment,
            RatingAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.approvalLimit = approvalLimit;
        this.cost = cost;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getCost() {
        return cost;
    }

    public String getSegment() {
        return segment;
    }

    public RatingAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RatingAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingAgreementStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RatingAgreementStatus.REVOKED || next == RatingAgreementStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == RatingAgreementStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round((approvalLimit + cost) * 100.0) / 100.0;
    }

    public RatingAgreement copy() {
        return new RatingAgreement(code, name, ledgerCode, approvalLimit, cost, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
