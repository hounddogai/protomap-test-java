package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A lenient driver digest. Its code is unique within a tenant. */
public final class LenientDriverDigest {
    private final String code;
    private final String title;
    private final String region;
    private final int valueDate;
    private final Map<String, String> attributes;
    private final String unit;
    private final int graceDays;
    private final String segment;
    private final String currency;
    private LenientDriverDigestStatus status;

    public LenientDriverDigest(
            String code,
            String title,
            String region,
            int valueDate,
            Map<String, String> attributes,
            String unit,
            int graceDays,
            String segment,
            String currency,
            LenientDriverDigestStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.valueDate = valueDate;
        this.attributes = attributes;
        this.unit = unit;
        this.graceDays = graceDays;
        this.segment = segment;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public int getValueDate() {
        return valueDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getUnit() {
        return unit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSegment() {
        return segment;
    }

    public String getCurrency() {
        return currency;
    }

    public LenientDriverDigestStatus getStatus() {
        return status;
    }

    public void setStatus(LenientDriverDigestStatus status) {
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

    public boolean canMoveTo(LenientDriverDigestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LenientDriverDigestStatus.DONE || next == LenientDriverDigestStatus.FAILED;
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

    public void moveTo(LenientDriverDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient driver digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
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
        return Math.round((double) graceDays * (double) valueDate * 100.0) / 100.0;
    }

    public LenientDriverDigest copy() {
        return new LenientDriverDigest(
                code,
                title,
                region,
                valueDate,
                attributes,
                unit,
                graceDays,
                segment,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
