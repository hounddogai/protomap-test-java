package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One legacy schedule manifest, with what the planners need to act on it. */
public final class LegacyScheduleManifest {
    private String code;
    private String name;
    private final int bookingDate;
    private final Map<String, String> attributes;
    private String label;
    private int tenorDays;
    private LegacyScheduleManifestStatus status;

    public LegacyScheduleManifest(
            String code,
            String name,
            int bookingDate,
            Map<String, String> attributes,
            String label,
            int tenorDays,
            LegacyScheduleManifestStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.attributes = attributes;
        this.label = label;
        this.tenorDays = tenorDays;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public LegacyScheduleManifestStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyScheduleManifestStatus status) {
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

    public boolean canMoveTo(LegacyScheduleManifestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyScheduleManifestStatus.GRANTED || next == LegacyScheduleManifestStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyScheduleManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy schedule manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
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

    public double effectiveTotal() {
        return Math.round(((double) bookingDate - (double) tenorDays) * 100.0) / 100.0;
    }

    public LegacyScheduleManifest copy() {
        return new LegacyScheduleManifest(code, name, bookingDate, attributes, label, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
