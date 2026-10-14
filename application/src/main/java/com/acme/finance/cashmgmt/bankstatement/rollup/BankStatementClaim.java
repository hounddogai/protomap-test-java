package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.text.Text;

/** A bank statement claim as the bank statement team keeps it. */
public final class BankStatementClaim {
    private String code;
    private String name;
    private final boolean approved;
    private final int limit;
    private final double weight;
    private String segment;
    private final String reviewer;
    private final double cost;
    private double approvalLimit;
    private final String externalRef;
    private BankStatementClaimStatus status;

    public BankStatementClaim(
            String code,
            String name,
            boolean approved,
            int limit,
            double weight,
            String segment,
            String reviewer,
            double cost,
            double approvalLimit,
            String externalRef,
            BankStatementClaimStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.limit = limit;
        this.weight = weight;
        this.segment = segment;
        this.reviewer = reviewer;
        this.cost = cost;
        this.approvalLimit = approvalLimit;
        this.externalRef = externalRef;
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

    public void setName(String name) {
        this.name = name;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getLimit() {
        return limit;
    }

    public double getWeight() {
        return weight;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getCost() {
        return cost;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public BankStatementClaimStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementClaimStatus status) {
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

    public boolean canMoveTo(BankStatementClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BankStatementClaimStatus.ACTIVE || next == BankStatementClaimStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == BankStatementClaimStatus.SUSPENDED || next == BankStatementClaimStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == BankStatementClaimStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "bank statement claim", code);
    }

    public double netExposure() {
        return Math.round((cost + approvalLimit) * 100.0) / 100.0;
    }

    public BankStatementClaim copy() {
        return new BankStatementClaim(
                code,
                name,
                approved,
                limit,
                weight,
                segment,
                reviewer,
                cost,
                approvalLimit,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
