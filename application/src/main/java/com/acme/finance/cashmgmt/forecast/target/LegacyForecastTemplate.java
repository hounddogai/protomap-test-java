package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A legacy forecast template. Its code is unique within a tenant. */
public final class LegacyForecastTemplate {
    private final String code;
    private final String label;
    private final Map<String, String> attributes;
    private final int bookingDate;
    private final String notes;
    private LegacyForecastTemplateStatus status;

    public LegacyForecastTemplate(
            String code,
            String label,
            Map<String, String> attributes,
            int bookingDate,
            String notes,
            LegacyForecastTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.bookingDate = bookingDate;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getNotes() {
        return notes;
    }

    public LegacyForecastTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyForecastTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyForecastTemplateStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == LegacyForecastTemplateStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LegacyForecastTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy forecast template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy forecast template", code);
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

    public double measuredValue() {
        return (double) bookingDate;
    }

    public LegacyForecastTemplate copy() {
        return new LegacyForecastTemplate(code, label, attributes, bookingDate, notes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
