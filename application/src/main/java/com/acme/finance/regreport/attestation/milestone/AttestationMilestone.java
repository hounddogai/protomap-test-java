package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.text.Text;

/** A attestation milestone. Its code is unique within a tenant. */
public final class AttestationMilestone {
    private final String code;
    private final String name;
    private int version;
    private final String summary;
    private final double principal;
    private final String glAccount;
    private final double interestRate;
    private final String checksum;
    private final double taxRate;
    private final double cost;
    private AttestationMilestoneStatus status;

    public AttestationMilestone(
            String code,
            String name,
            int version,
            String summary,
            double principal,
            String glAccount,
            double interestRate,
            String checksum,
            double taxRate,
            double cost,
            AttestationMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.summary = summary;
        this.principal = principal;
        this.glAccount = glAccount;
        this.interestRate = interestRate;
        this.checksum = checksum;
        this.taxRate = taxRate;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSummary() {
        return summary;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getCost() {
        return cost;
    }

    public AttestationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationMilestoneStatus status) {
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

    public boolean canMoveTo(AttestationMilestoneStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AttestationMilestoneStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AttestationMilestoneStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AttestationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round(principal * (double) version * 100.0) / 100.0;
    }

    public AttestationMilestone copy() {
        return new AttestationMilestone(
                code,
                name,
                version,
                summary,
                principal,
                glAccount,
                interestRate,
                checksum,
                taxRate,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
