package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.text.Text;

/** A bank statement override as the bank statement team keeps it. */
public final class BankStatementOverride {
    private String code;
    private String name;
    private final double rate;
    private final double approvalLimit;
    private String costCenter;
    private BankStatementOverrideStatus status;

    public BankStatementOverride(
            String code,
            String name,
            double rate,
            double approvalLimit,
            String costCenter,
            BankStatementOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.approvalLimit = approvalLimit;
        this.costCenter = costCenter;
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

    public double getRate() {
        return rate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public BankStatementOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementOverrideStatus status) {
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

    public boolean canMoveTo(BankStatementOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == BankStatementOverrideStatus.RESOLVED || next == BankStatementOverrideStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == BankStatementOverrideStatus.REOPENED;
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

    public void moveTo(BankStatementOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round((approvalLimit - rate) * 100.0) / 100.0;
    }

    public BankStatementOverride copy() {
        return new BankStatementOverride(code, name, rate, approvalLimit, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
