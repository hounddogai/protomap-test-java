package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a right of use policy and its current status. */
public final class RightOfUsePolicy {
    private String code;
    private final String title;
    private final double floorValue;
    private String summary;
    private final String unit;
    private int bookingDate;
    private final Map<String, String> attributes;
    private final String region;
    private final String locale;
    private final String entityCode;
    private RightOfUsePolicyStatus status;

    public RightOfUsePolicy(
            String code,
            String title,
            double floorValue,
            String summary,
            String unit,
            int bookingDate,
            Map<String, String> attributes,
            String region,
            String locale,
            String entityCode,
            RightOfUsePolicyStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.summary = summary;
        this.unit = unit;
        this.bookingDate = bookingDate;
        this.attributes = attributes;
        this.region = region;
        this.locale = locale;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getUnit() {
        return unit;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getRegion() {
        return region;
    }

    public String getLocale() {
        return locale;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public RightOfUsePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUsePolicyStatus status) {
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

    public boolean canMoveTo(RightOfUsePolicyStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == RightOfUsePolicyStatus.RUNNING || next == RightOfUsePolicyStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RightOfUsePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "right of use policy", code);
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

    public double weightedExposure() {
        return Math.round(((double) bookingDate + floorValue) * 100.0) / 100.0;
    }

    public RightOfUsePolicy copy() {
        return new RightOfUsePolicy(
                code,
                title,
                floorValue,
                summary,
                unit,
                bookingDate,
                attributes,
                region,
                locale,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
