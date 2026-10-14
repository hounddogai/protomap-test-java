package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A pending forecast slot as the forecast team keeps it. */
public final class PendingForecastSlot {
    private final String code;
    private final String label;
    private final double discount;
    private final Map<String, String> attributes;
    private final String segment;
    private final int graceDays;
    private final int limit;
    private final int bookingDate;
    private final String invoiceRef;
    private PendingForecastSlotStatus status;

    public PendingForecastSlot(
            String code,
            String label,
            double discount,
            Map<String, String> attributes,
            String segment,
            int graceDays,
            int limit,
            int bookingDate,
            String invoiceRef,
            PendingForecastSlotStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.attributes = attributes;
        this.segment = segment;
        this.graceDays = graceDays;
        this.limit = limit;
        this.bookingDate = bookingDate;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getDiscount() {
        return discount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSegment() {
        return segment;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getLimit() {
        return limit;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public PendingForecastSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PendingForecastSlotStatus status) {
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

    public boolean canMoveTo(PendingForecastSlotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PendingForecastSlotStatus.READY || next == PendingForecastSlotStatus.STOPPED;
            }
            case READY -> {
                return next == PendingForecastSlotStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PendingForecastSlotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingForecastSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending forecast slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedVolume() {
        return Math.round(((double) graceDays - (double) bookingDate) * 100.0) / 100.0;
    }

    public PendingForecastSlot copy() {
        return new PendingForecastSlot(
                code,
                label,
                discount,
                attributes,
                segment,
                graceDays,
                limit,
                bookingDate,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
