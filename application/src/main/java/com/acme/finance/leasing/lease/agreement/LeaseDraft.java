package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a lease draft and its current status. */
public final class LeaseDraft {
    private final String code;
    private final String title;
    private final double rate;
    private final int limit;
    private final String phone;
    private final String invoiceRef;
    private LeaseDraftStatus status;

    public LeaseDraft(
            String code,
            String title,
            double rate,
            int limit,
            String phone,
            String invoiceRef,
            LeaseDraftStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.limit = limit;
        this.phone = phone;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public int getLimit() {
        return limit;
    }

    public String getPhone() {
        return phone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public LeaseDraftStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseDraftStatus status) {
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

    public boolean canMoveTo(LeaseDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == LeaseDraftStatus.REVOKED;
            }
            case REVOKED -> {
                return next == LeaseDraftStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LeaseDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) limit + rate) * 100.0) / 100.0;
    }

    public LeaseDraft copy() {
        return new LeaseDraft(code, title, rate, limit, phone, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
