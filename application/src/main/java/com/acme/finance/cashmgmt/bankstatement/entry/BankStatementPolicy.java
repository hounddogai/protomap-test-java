package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.text.Text;

/** One bank statement policy, with what the planners need to act on it. */
public final class BankStatementPolicy {
    private String code;
    private String name;
    private double taxRate;
    private final boolean approved;
    private final double principal;
    private final String counterparty;
    private final String invoiceRef;
    private int retries;
    private final boolean archived;
    private final String segment;
    private BankStatementPolicyStatus status;

    public BankStatementPolicy(
            String code,
            String name,
            double taxRate,
            boolean approved,
            double principal,
            String counterparty,
            String invoiceRef,
            int retries,
            boolean archived,
            String segment,
            BankStatementPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.approved = approved;
        this.principal = principal;
        this.counterparty = counterparty;
        this.invoiceRef = invoiceRef;
        this.retries = retries;
        this.archived = archived;
        this.segment = segment;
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

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSegment() {
        return segment;
    }

    public BankStatementPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementPolicyStatus status) {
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

    public boolean canMoveTo(BankStatementPolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BankStatementPolicyStatus.REVOKED || next == BankStatementPolicyStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == BankStatementPolicyStatus.EXPIRED;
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

    public void moveTo(BankStatementPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "bank statement policy", code);
    }

    public double projectedValue() {
        return Math.round((taxRate + principal) * 100.0) / 100.0;
    }

    public BankStatementPolicy copy() {
        return new BankStatementPolicy(
                code,
                name,
                taxRate,
                approved,
                principal,
                counterparty,
                invoiceRef,
                retries,
                archived,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
