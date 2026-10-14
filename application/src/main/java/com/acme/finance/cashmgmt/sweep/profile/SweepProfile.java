package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A sweep profile as the sweep team keeps it. */
public final class SweepProfile {
    private final String code;
    private final String label;
    private final double margin;
    private final Map<String, String> attributes;
    private final int bookingDate;
    private final String description;
    private SweepProfileStatus status;

    public SweepProfile(
            String code,
            String label,
            double margin,
            Map<String, String> attributes,
            int bookingDate,
            String description,
            SweepProfileStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.attributes = attributes;
        this.bookingDate = bookingDate;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMargin() {
        return margin;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getDescription() {
        return description;
    }

    public SweepProfileStatus getStatus() {
        return status;
    }

    public void setStatus(SweepProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SweepProfileStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SweepProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "sweep profile", code);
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

    public double weightedVolume() {
        return Math.round((margin + (double) bookingDate) * 100.0) / 100.0;
    }

    public SweepProfile copy() {
        return new SweepProfile(code, label, margin, attributes, bookingDate, description, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
