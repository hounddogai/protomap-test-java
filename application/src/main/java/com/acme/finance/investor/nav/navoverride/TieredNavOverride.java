package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a tiered nav override and its current status. */
public final class TieredNavOverride {
    private final String code;
    private final String title;
    private final boolean archived;
    private final int capacity;
    private final String externalRef;
    private int startsAt;
    private final String country;
    private final String currency;
    private final String fiscalPeriod;
    private final Map<String, String> attributes;
    private TieredNavOverrideStatus status;

    public TieredNavOverride(
            String code,
            String title,
            boolean archived,
            int capacity,
            String externalRef,
            int startsAt,
            String country,
            String currency,
            String fiscalPeriod,
            Map<String, String> attributes,
            TieredNavOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.capacity = capacity;
        this.externalRef = externalRef;
        this.startsAt = startsAt;
        this.country = country;
        this.currency = currency;
        this.fiscalPeriod = fiscalPeriod;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCountry() {
        return country;
    }

    public String getCurrency() {
        return currency;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public TieredNavOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(TieredNavOverrideStatus status) {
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

    public boolean canMoveTo(TieredNavOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredNavOverrideStatus.DONE;
            }
            case QUEUED -> {
                return next == TieredNavOverrideStatus.DONE || next == TieredNavOverrideStatus.FAILED;
            }
            case RUNNING -> {
                return next == TieredNavOverrideStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredNavOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered nav override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tiered nav override", code);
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

    public double projectedLoad() {
        return Math.round(((double) capacity - (double) startsAt) * 100.0) / 100.0;
    }

    public TieredNavOverride copy() {
        return new TieredNavOverride(
                code,
                title,
                archived,
                capacity,
                externalRef,
                startsAt,
                country,
                currency,
                fiscalPeriod,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
