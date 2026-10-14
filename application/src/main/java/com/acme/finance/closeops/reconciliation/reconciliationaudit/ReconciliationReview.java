package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.text.Text;

/** A reconciliation review as the reconciliation team keeps it. */
public final class ReconciliationReview {
    private final String code;
    private String title;
    private final double taxRate;
    private final String invoiceRef;
    private String glAccount;
    private ReconciliationReviewStatus status;

    public ReconciliationReview(
            String code,
            String title,
            double taxRate,
            String invoiceRef,
            String glAccount,
            ReconciliationReviewStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.invoiceRef = invoiceRef;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public ReconciliationReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationReviewStatus status) {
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

    public boolean canMoveTo(ReconciliationReviewStatus next) {
        switch (status) {
            case NEW -> {
                return next == ReconciliationReviewStatus.RUNNING || next == ReconciliationReviewStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ReconciliationReviewStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "reconciliation review", code);
    }

    public double measuredValue() {
        return taxRate;
    }

    public ReconciliationReview copy() {
        return new ReconciliationReview(code, title, taxRate, invoiceRef, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
