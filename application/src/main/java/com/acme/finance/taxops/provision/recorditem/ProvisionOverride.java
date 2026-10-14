package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One provision override, with what the planners need to act on it. */
public final class ProvisionOverride {
    private final String code;
    private final String name;
    private final int bookingDate;
    private int startsAt;
    private final Map<String, String> attributes;
    private double ceiling;
    private final String label;
    private double floorValue;
    private final boolean pinned;
    private final boolean active;
    private ProvisionOverrideStatus status;

    public ProvisionOverride(
            String code,
            String name,
            int bookingDate,
            int startsAt,
            Map<String, String> attributes,
            double ceiling,
            String label,
            double floorValue,
            boolean pinned,
            boolean active,
            ProvisionOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.startsAt = startsAt;
        this.attributes = attributes;
        this.ceiling = ceiling;
        this.label = label;
        this.floorValue = floorValue;
        this.pinned = pinned;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isActive() {
        return active;
    }

    public ProvisionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionOverrideStatus status) {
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

    public boolean canMoveTo(ProvisionOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ProvisionOverrideStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "provision override", code);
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
        return Math.round(((double) bookingDate + ceiling) * 100.0) / 100.0;
    }

    public ProvisionOverride copy() {
        return new ProvisionOverride(
                code,
                name,
                bookingDate,
                startsAt,
                attributes,
                ceiling,
                label,
                floorValue,
                pinned,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
