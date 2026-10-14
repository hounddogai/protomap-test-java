package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.text.Text;

/** A renewal policy. Its code is unique within a tenant. */
public final class RenewalPolicy {
    private final String code;
    private final String name;
    private final double margin;
    private final double budget;
    private int version;
    private final int durationMinutes;
    private final double approvalLimit;
    private final String source;
    private final String ledgerCode;
    private final double interestRate;
    private final String checksum;
    private RenewalPolicyStatus status;

    public RenewalPolicy(
            String code,
            String name,
            double margin,
            double budget,
            int version,
            int durationMinutes,
            double approvalLimit,
            String source,
            String ledgerCode,
            double interestRate,
            String checksum,
            RenewalPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.budget = budget;
        this.version = version;
        this.durationMinutes = durationMinutes;
        this.approvalLimit = approvalLimit;
        this.source = source;
        this.ledgerCode = ledgerCode;
        this.interestRate = interestRate;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMargin() {
        return margin;
    }

    public double getBudget() {
        return budget;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getSource() {
        return source;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public RenewalPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RenewalPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RenewalPolicyStatus.IN_REVIEW || next == RenewalPolicyStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == RenewalPolicyStatus.RESOLVED || next == RenewalPolicyStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == RenewalPolicyStatus.REOPENED || next == RenewalPolicyStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RenewalPolicyStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RenewalPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "renewal policy", code);
    }

    public double netValue() {
        return Math.round((budget + approvalLimit) * 100.0) / 100.0;
    }

    public RenewalPolicy copy() {
        return new RenewalPolicy(
                code,
                name,
                margin,
                budget,
                version,
                durationMinutes,
                approvalLimit,
                source,
                ledgerCode,
                interestRate,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
