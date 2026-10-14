package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.text.Text;

/** A plan version rule. Its code is unique within a tenant. */
public final class PlanVersionRule {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final String checksum;
    private final String category;
    private final double interestRate;
    private final String ownerId;
    private final double approvalLimit;
    private PlanVersionRuleStatus status;

    public PlanVersionRule(
            String code,
            String label,
            String fiscalPeriod,
            String checksum,
            String category,
            double interestRate,
            String ownerId,
            double approvalLimit,
            PlanVersionRuleStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.checksum = checksum;
        this.category = category;
        this.interestRate = interestRate;
        this.ownerId = ownerId;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCategory() {
        return category;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PlanVersionRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionRuleStatus status) {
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

    public boolean canMoveTo(PlanVersionRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PlanVersionRuleStatus.GRANTED || next == PlanVersionRuleStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PlanVersionRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedExposure() {
        return Math.round((approvalLimit - interestRate) * 100.0) / 100.0;
    }

    public PlanVersionRule copy() {
        return new PlanVersionRule(
                code,
                label,
                fiscalPeriod,
                checksum,
                category,
                interestRate,
                ownerId,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
