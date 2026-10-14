package com.acme.finance.revrec.billing.group;

import com.acme.finance.kit.text.Text;

/** A billing exception as the billing team keeps it. */
public final class BillingException {
    private final String code;
    private final String title;
    private final String invoiceRef;
    private final double principal;
    private int createdAt;
    private BillingExceptionStatus status;

    public BillingException(
            String code,
            String title,
            String invoiceRef,
            double principal,
            int createdAt,
            BillingExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.principal = principal;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public BillingExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(BillingExceptionStatus status) {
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

    public boolean canMoveTo(BillingExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == BillingExceptionStatus.REOPENED || next == BillingExceptionStatus.ARCHIVED;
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

    public void moveTo(BillingExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "billing exception", code);
    }

    public double effectiveVolume() {
        return Math.round((principal + (double) createdAt) * 100.0) / 100.0;
    }

    public BillingException copy() {
        return new BillingException(code, title, invoiceRef, principal, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
