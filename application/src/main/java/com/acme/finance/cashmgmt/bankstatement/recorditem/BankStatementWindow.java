package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a bank statement window and its current status. */
public final class BankStatementWindow {
    private String code;
    private String name;
    private final String invoiceRef;
    private String reviewer;
    private final String locale;
    private double approvalLimit;
    private BankStatementWindowStatus status;

    public BankStatementWindow(
            String code,
            String name,
            String invoiceRef,
            String reviewer,
            String locale,
            double approvalLimit,
            BankStatementWindowStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.locale = locale;
        this.approvalLimit = approvalLimit;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getLocale() {
        return locale;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public BankStatementWindowStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == BankStatementWindowStatus.QUEUED || next == BankStatementWindowStatus.RUNNING;
            }
            case QUEUED -> {
                return next == BankStatementWindowStatus.RUNNING || next == BankStatementWindowStatus.DONE;
            }
            case RUNNING -> {
                return next == BankStatementWindowStatus.DONE;
            }
            case DONE -> {
                return next == BankStatementWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public BankStatementWindow copy() {
        return new BankStatementWindow(code, name, invoiceRef, reviewer, locale, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
