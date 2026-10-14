package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a purchase card summary and its current status. */
public final class PurchaseCardSummary {
    private final String code;
    private final String name;
    private final String description;
    private final String costCenter;
    private int version;
    private final int bookingDate;
    private final String invoiceRef;
    private final int quantity;
    private final String locale;
    private final String currency;
    private final int priority;
    private PurchaseCardSummaryStatus status;

    public PurchaseCardSummary(
            String code,
            String name,
            String description,
            String costCenter,
            int version,
            int bookingDate,
            String invoiceRef,
            int quantity,
            String locale,
            String currency,
            int priority,
            PurchaseCardSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.costCenter = costCenter;
        this.version = version;
        this.bookingDate = bookingDate;
        this.invoiceRef = invoiceRef;
        this.quantity = quantity;
        this.locale = locale;
        this.currency = currency;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getLocale() {
        return locale;
    }

    public String getCurrency() {
        return currency;
    }

    public int getPriority() {
        return priority;
    }

    public PurchaseCardSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardSummaryStatus status) {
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

    public boolean canMoveTo(PurchaseCardSummaryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PurchaseCardSummaryStatus.FAILED;
            }
            case DONE -> {
                return next == PurchaseCardSummaryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round((double) bookingDate * (double) priority * 100.0) / 100.0;
    }

    public PurchaseCardSummary copy() {
        return new PurchaseCardSummary(
                code,
                name,
                description,
                costCenter,
                version,
                bookingDate,
                invoiceRef,
                quantity,
                locale,
                currency,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
