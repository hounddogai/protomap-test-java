package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.text.Text;

/** A default vendor spend group. Its code is unique within a tenant. */
public final class DefaultVendorSpendGroup {
    private final String code;
    private final String name;
    private final int graceDays;
    private final double ratio;
    private final int attempts;
    private String invoiceRef;
    private String segment;
    private final String description;
    private final String currency;
    private final double margin;
    private DefaultVendorSpendGroupStatus status;

    public DefaultVendorSpendGroup(
            String code,
            String name,
            int graceDays,
            double ratio,
            int attempts,
            String invoiceRef,
            String segment,
            String description,
            String currency,
            double margin,
            DefaultVendorSpendGroupStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.ratio = ratio;
        this.attempts = attempts;
        this.invoiceRef = invoiceRef;
        this.segment = segment;
        this.description = description;
        this.currency = currency;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getRatio() {
        return ratio;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getDescription() {
        return description;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMargin() {
        return margin;
    }

    public DefaultVendorSpendGroupStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultVendorSpendGroupStatus status) {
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

    public boolean canMoveTo(DefaultVendorSpendGroupStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DefaultVendorSpendGroupStatus.PENDING || next == DefaultVendorSpendGroupStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == DefaultVendorSpendGroupStatus.ACTIVE;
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
                return next == DefaultVendorSpendGroupStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DefaultVendorSpendGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default vendor spend group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "default vendor spend group", code);
    }

    public double projectedVolume() {
        return Math.round((margin - (double) attempts) * 100.0) / 100.0;
    }

    public DefaultVendorSpendGroup copy() {
        return new DefaultVendorSpendGroup(
                code,
                name,
                graceDays,
                ratio,
                attempts,
                invoiceRef,
                segment,
                description,
                currency,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
