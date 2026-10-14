package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A pending fund slot as the fund team keeps it. */
public final class PendingFundSlot {
    private String code;
    private final String name;
    private double ceiling;
    private final Map<String, String> attributes;
    private final String source;
    private String timezone;
    private int bookingDate;
    private final String counterparty;
    private PendingFundSlotStatus status;

    public PendingFundSlot(
            String code,
            String name,
            double ceiling,
            Map<String, String> attributes,
            String source,
            String timezone,
            int bookingDate,
            String counterparty,
            PendingFundSlotStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.attributes = attributes;
        this.source = source;
        this.timezone = timezone;
        this.bookingDate = bookingDate;
        this.counterparty = counterparty;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSource() {
        return source;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public PendingFundSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PendingFundSlotStatus status) {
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

    public boolean canMoveTo(PendingFundSlotStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingFundSlotStatus.QUEUED || next == PendingFundSlotStatus.RUNNING;
            }
            case QUEUED -> {
                return next == PendingFundSlotStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PendingFundSlotStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PendingFundSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending fund slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public double projectedValue() {
        return Math.round((double) bookingDate * ceiling * 100.0) / 100.0;
    }

    public PendingFundSlot copy() {
        return new PendingFundSlot(
                code,
                name,
                ceiling,
                attributes,
                source,
                timezone,
                bookingDate,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
