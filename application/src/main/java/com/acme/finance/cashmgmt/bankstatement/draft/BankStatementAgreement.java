package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.text.Text;

/** A bank statement agreement as the bank statement team keeps it. */
public final class BankStatementAgreement {
    private final String code;
    private String name;
    private final int priority;
    private double minimum;
    private final double fxRate;
    private final double approvalLimit;
    private final double taxRate;
    private String category;
    private final int tenorDays;
    private final int graceDays;
    private BankStatementAgreementStatus status;

    public BankStatementAgreement(
            String code,
            String name,
            int priority,
            double minimum,
            double fxRate,
            double approvalLimit,
            double taxRate,
            String category,
            int tenorDays,
            int graceDays,
            BankStatementAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.minimum = minimum;
        this.fxRate = fxRate;
        this.approvalLimit = approvalLimit;
        this.taxRate = taxRate;
        this.category = category;
        this.tenorDays = tenorDays;
        this.graceDays = graceDays;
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

    public int getPriority() {
        return priority;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public BankStatementAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementAgreementStatus status) {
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

    public boolean canMoveTo(BankStatementAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == BankStatementAgreementStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == BankStatementAgreementStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) graceDays - (double) tenorDays) * 100.0) / 100.0;
    }

    public BankStatementAgreement copy() {
        return new BankStatementAgreement(
                code,
                name,
                priority,
                minimum,
                fxRate,
                approvalLimit,
                taxRate,
                category,
                tenorDays,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
