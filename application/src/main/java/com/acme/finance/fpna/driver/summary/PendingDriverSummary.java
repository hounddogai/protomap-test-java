package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A pending driver summary. Its code is unique within a tenant. */
public final class PendingDriverSummary {
    private String code;
    private String name;
    private final Map<String, String> attributes;
    private int graceDays;
    private double rate;
    private String currency;
    private PendingDriverSummaryStatus status;

    public PendingDriverSummary(
            String code,
            String name,
            Map<String, String> attributes,
            int graceDays,
            double rate,
            String currency,
            PendingDriverSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.graceDays = graceDays;
        this.rate = rate;
        this.currency = currency;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public PendingDriverSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(PendingDriverSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingDriverSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PendingDriverSummaryStatus.IN_REVIEW || next == PendingDriverSummaryStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PendingDriverSummaryStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PendingDriverSummaryStatus.REOPENED || next == PendingDriverSummaryStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingDriverSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending driver summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending driver summary", code);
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
        return Math.round((rate - (double) graceDays) * 100.0) / 100.0;
    }

    public PendingDriverSummary copy() {
        return new PendingDriverSummary(code, name, attributes, graceDays, rate, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
