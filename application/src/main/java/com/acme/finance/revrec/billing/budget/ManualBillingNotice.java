package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.text.Text;

/** A manual billing notice as the billing team keeps it. */
public final class ManualBillingNotice {
    private final String code;
    private final String label;
    private final double score;
    private final int retries;
    private final int capacity;
    private final int graceDays;
    private final double discount;
    private final String locale;
    private final int limit;
    private final String segment;
    private final int bookingDate;
    private ManualBillingNoticeStatus status;

    public ManualBillingNotice(
            String code,
            String label,
            double score,
            int retries,
            int capacity,
            int graceDays,
            double discount,
            String locale,
            int limit,
            String segment,
            int bookingDate,
            ManualBillingNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.retries = retries;
        this.capacity = capacity;
        this.graceDays = graceDays;
        this.discount = discount;
        this.locale = locale;
        this.limit = limit;
        this.segment = segment;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public int getRetries() {
        return retries;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getDiscount() {
        return discount;
    }

    public String getLocale() {
        return locale;
    }

    public int getLimit() {
        return limit;
    }

    public String getSegment() {
        return segment;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ManualBillingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ManualBillingNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualBillingNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ManualBillingNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ManualBillingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual billing notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedValue() {
        return Math.round((double) bookingDate * (double) graceDays * 100.0) / 100.0;
    }

    public ManualBillingNotice copy() {
        return new ManualBillingNotice(
                code,
                label,
                score,
                retries,
                capacity,
                graceDays,
                discount,
                locale,
                limit,
                segment,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
