package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.text.Text;

/** A template digest as the template team keeps it. */
public final class TemplateDigest {
    private String code;
    private String name;
    private final double cost;
    private final int bookingDate;
    private final String invoiceRef;
    private TemplateDigestStatus status;

    public TemplateDigest(
            String code,
            String name,
            double cost,
            int bookingDate,
            String invoiceRef,
            TemplateDigestStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.bookingDate = bookingDate;
        this.invoiceRef = invoiceRef;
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

    public double getCost() {
        return cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public TemplateDigestStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TemplateDigestStatus.SCHEDULED || next == TemplateDigestStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == TemplateDigestStatus.COMPLETED || next == TemplateDigestStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == TemplateDigestStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) bookingDate - cost) * 100.0) / 100.0;
    }

    public TemplateDigest copy() {
        return new TemplateDigest(code, name, cost, bookingDate, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
