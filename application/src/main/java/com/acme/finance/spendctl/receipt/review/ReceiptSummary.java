package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.text.Text;

/** A receipt summary as the receipt team keeps it. */
public final class ReceiptSummary {
    private String code;
    private String name;
    private final String unit;
    private int quantity;
    private final String currency;
    private final String locale;
    private final boolean visible;
    private final int bookingDate;
    private ReceiptSummaryStatus status;

    public ReceiptSummary(
            String code,
            String name,
            String unit,
            int quantity,
            String currency,
            String locale,
            boolean visible,
            int bookingDate,
            ReceiptSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.quantity = quantity;
        this.currency = currency;
        this.locale = locale;
        this.visible = visible;
        this.bookingDate = bookingDate;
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

    public String getUnit() {
        return unit;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCurrency() {
        return currency;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ReceiptSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ReceiptSummaryStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ReceiptSummaryStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ReceiptSummaryStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) quantity - (double) bookingDate) * 100.0) / 100.0;
    }

    public ReceiptSummary copy() {
        return new ReceiptSummary(code, name, unit, quantity, currency, locale, visible, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
