package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a fallback driver baseline and its current status. */
public final class FallbackDriverBaseline {
    private final String code;
    private final String title;
    private final String contactEmail;
    private final int bookingDate;
    private final Map<String, String> attributes;
    private final String costCenter;
    private final String locale;
    private final int priority;
    private final double exposure;
    private FallbackDriverBaselineStatus status;

    public FallbackDriverBaseline(
            String code,
            String title,
            String contactEmail,
            int bookingDate,
            Map<String, String> attributes,
            String costCenter,
            String locale,
            int priority,
            double exposure,
            FallbackDriverBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.bookingDate = bookingDate;
        this.attributes = attributes;
        this.costCenter = costCenter;
        this.locale = locale;
        this.priority = priority;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getLocale() {
        return locale;
    }

    public int getPriority() {
        return priority;
    }

    public double getExposure() {
        return exposure;
    }

    public FallbackDriverBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackDriverBaselineStatus status) {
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

    public boolean canMoveTo(FallbackDriverBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == FallbackDriverBaselineStatus.STOPPED;
            }
            case DRAINING -> {
                return next == FallbackDriverBaselineStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FallbackDriverBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback driver baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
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

    public double netExposure() {
        return Math.round((double) priority * exposure * 100.0) / 100.0;
    }

    public FallbackDriverBaseline copy() {
        return new FallbackDriverBaseline(
                code,
                title,
                contactEmail,
                bookingDate,
                attributes,
                costCenter,
                locale,
                priority,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
