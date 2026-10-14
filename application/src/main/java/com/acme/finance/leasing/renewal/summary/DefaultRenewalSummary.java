package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.text.Text;

/** A default renewal summary as the renewal team keeps it. */
public final class DefaultRenewalSummary {
    private final String code;
    private final String title;
    private final double margin;
    private final String invoiceRef;
    private final int limit;
    private final int graceDays;
    private DefaultRenewalSummaryStatus status;

    public DefaultRenewalSummary(
            String code,
            String title,
            double margin,
            String invoiceRef,
            int limit,
            int graceDays,
            DefaultRenewalSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.invoiceRef = invoiceRef;
        this.limit = limit;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getLimit() {
        return limit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public DefaultRenewalSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultRenewalSummaryStatus status) {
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

    public boolean canMoveTo(DefaultRenewalSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DefaultRenewalSummaryStatus.ACTIVE || next == DefaultRenewalSummaryStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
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
                return next == DefaultRenewalSummaryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DefaultRenewalSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default renewal summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) graceDays + margin) * 100.0) / 100.0;
    }

    public DefaultRenewalSummary copy() {
        return new DefaultRenewalSummary(code, title, margin, invoiceRef, limit, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
