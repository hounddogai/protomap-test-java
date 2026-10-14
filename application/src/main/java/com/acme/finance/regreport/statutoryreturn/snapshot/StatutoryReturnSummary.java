package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a statutory return summary and its current status. */
public final class StatutoryReturnSummary {
    private final String code;
    private final String label;
    private final String counterparty;
    private final double exposure;
    private final int bookingDate;
    private final String externalRef;
    private final Map<String, String> attributes;
    private StatutoryReturnSummaryStatus status;

    public StatutoryReturnSummary(
            String code,
            String label,
            String counterparty,
            double exposure,
            int bookingDate,
            String externalRef,
            Map<String, String> attributes,
            StatutoryReturnSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.exposure = exposure;
        this.bookingDate = bookingDate;
        this.externalRef = externalRef;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getExposure() {
        return exposure;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public StatutoryReturnSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnSummaryStatus status) {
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

    public boolean canMoveTo(StatutoryReturnSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StatutoryReturnSummaryStatus.GRANTED;
            }
            case GRANTED -> {
                return next == StatutoryReturnSummaryStatus.REVOKED || next == StatutoryReturnSummaryStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == StatutoryReturnSummaryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return summary %s cannot move from %s to %s", code, status, next));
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

    public double netVolume() {
        return Math.round((exposure - (double) bookingDate) * 100.0) / 100.0;
    }

    public StatutoryReturnSummary copy() {
        return new StatutoryReturnSummary(
                code,
                label,
                counterparty,
                exposure,
                bookingDate,
                externalRef,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
