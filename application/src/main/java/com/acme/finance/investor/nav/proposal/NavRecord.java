package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A nav record as the nav team keeps it. */
public final class NavRecord {
    private String code;
    private String label;
    private final double threshold;
    private double exposure;
    private final int bookingDate;
    private double ceiling;
    private final Map<String, String> attributes;
    private final double maximum;
    private NavRecordStatus status;

    public NavRecord(
            String code,
            String label,
            double threshold,
            double exposure,
            int bookingDate,
            double ceiling,
            Map<String, String> attributes,
            double maximum,
            NavRecordStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.exposure = exposure;
        this.bookingDate = bookingDate;
        this.ceiling = ceiling;
        this.attributes = attributes;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getBookingDate() {
        return bookingDate;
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

    public double getMaximum() {
        return maximum;
    }

    public NavRecordStatus getStatus() {
        return status;
    }

    public void setStatus(NavRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavRecordStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == NavRecordStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == NavRecordStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(NavRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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

    public double projectedTotal() {
        return Math.round(exposure * ceiling * 100.0) / 100.0;
    }

    public NavRecord copy() {
        return new NavRecord(code, label, threshold, exposure, bookingDate, ceiling, attributes, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
