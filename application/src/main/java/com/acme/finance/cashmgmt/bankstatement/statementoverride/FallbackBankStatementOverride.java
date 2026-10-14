package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.text.Text;

/** A fallback bank statement override. Its code is unique within a tenant. */
public final class FallbackBankStatementOverride {
    private String code;
    private String name;
    private String glAccount;
    private final String source;
    private final String phone;
    private final double ceiling;
    private FallbackBankStatementOverrideStatus status;

    public FallbackBankStatementOverride(
            String code,
            String name,
            String glAccount,
            String source,
            String phone,
            double ceiling,
            FallbackBankStatementOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.source = source;
        this.phone = phone;
        this.ceiling = ceiling;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getSource() {
        return source;
    }

    public String getPhone() {
        return phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public FallbackBankStatementOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackBankStatementOverrideStatus status) {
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

    public boolean canMoveTo(FallbackBankStatementOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FallbackBankStatementOverrideStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == FallbackBankStatementOverrideStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == FallbackBankStatementOverrideStatus.REOPENED || next == FallbackBankStatementOverrideStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == FallbackBankStatementOverrideStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackBankStatementOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback bank statement override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return ceiling;
    }

    public FallbackBankStatementOverride copy() {
        return new FallbackBankStatementOverride(code, name, glAccount, source, phone, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
