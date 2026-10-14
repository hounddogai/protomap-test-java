package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.text.Text;

/** A adaptive plan version rule. Its code is unique within a tenant. */
public final class AdaptivePlanVersionRule {
    private final String code;
    private final String name;
    private final double principal;
    private final String ledgerCode;
    private final String checksum;
    private AdaptivePlanVersionRuleStatus status;

    public AdaptivePlanVersionRule(
            String code,
            String name,
            double principal,
            String ledgerCode,
            String checksum,
            AdaptivePlanVersionRuleStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.ledgerCode = ledgerCode;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getChecksum() {
        return checksum;
    }

    public AdaptivePlanVersionRuleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePlanVersionRuleStatus status) {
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

    public boolean canMoveTo(AdaptivePlanVersionRuleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptivePlanVersionRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive plan version rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return principal;
    }

    public AdaptivePlanVersionRule copy() {
        return new AdaptivePlanVersionRule(code, name, principal, ledgerCode, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
