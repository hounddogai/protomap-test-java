package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.text.Text;

/** A lease rule. Its code is unique within a tenant. */
public final class LeaseRule {
    private String code;
    private final String name;
    private final double principal;
    private double rate;
    private final double interestRate;
    private String counterparty;
    private final String checksum;
    private final String glAccount;
    private final String ownerId;
    private int tenorDays;
    private int version;
    private LeaseRuleStatus status;

    public LeaseRule(
            String code,
            String name,
            double principal,
            double rate,
            double interestRate,
            String counterparty,
            String checksum,
            String glAccount,
            String ownerId,
            int tenorDays,
            int version,
            LeaseRuleStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.rate = rate;
        this.interestRate = interestRate;
        this.counterparty = counterparty;
        this.checksum = checksum;
        this.glAccount = glAccount;
        this.ownerId = ownerId;
        this.tenorDays = tenorDays;
        this.version = version;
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

    public double getPrincipal() {
        return principal;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public LeaseRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseRuleStatus status) {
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

    public boolean canMoveTo(LeaseRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LeaseRuleStatus.VALIDATED || next == LeaseRuleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == LeaseRuleStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == LeaseRuleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LeaseRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netExposure() {
        return Math.round((principal - rate) * 100.0) / 100.0;
    }

    public LeaseRule copy() {
        return new LeaseRule(
                code,
                name,
                principal,
                rate,
                interestRate,
                counterparty,
                checksum,
                glAccount,
                ownerId,
                tenorDays,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
