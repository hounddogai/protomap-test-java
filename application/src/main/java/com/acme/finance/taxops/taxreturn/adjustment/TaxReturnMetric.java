package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.text.Text;

/** One tax return metric, with what the planners need to act on it. */
public final class TaxReturnMetric {
    private final String code;
    private final String label;
    private int quantity;
    private String checksum;
    private final int bookingDate;
    private final boolean active;
    private final double amount;
    private double maximum;
    private String channel;
    private final double ceiling;
    private final int limit;
    private TaxReturnMetricStatus status;

    public TaxReturnMetric(
            String code,
            String label,
            int quantity,
            String checksum,
            int bookingDate,
            boolean active,
            double amount,
            double maximum,
            String channel,
            double ceiling,
            int limit,
            TaxReturnMetricStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.checksum = checksum;
        this.bookingDate = bookingDate;
        this.active = active;
        this.amount = amount;
        this.maximum = maximum;
        this.channel = channel;
        this.ceiling = ceiling;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isActive() {
        return active;
    }

    public double getAmount() {
        return amount;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getLimit() {
        return limit;
    }

    public TaxReturnMetricStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnMetricStatus status) {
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

    public boolean canMoveTo(TaxReturnMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == TaxReturnMetricStatus.REVOKED;
            }
            case REVOKED -> {
                return next == TaxReturnMetricStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "tax return metric", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) bookingDate + amount) * 100.0) / 100.0;
    }

    public TaxReturnMetric copy() {
        return new TaxReturnMetric(
                code,
                label,
                quantity,
                checksum,
                bookingDate,
                active,
                amount,
                maximum,
                channel,
                ceiling,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
