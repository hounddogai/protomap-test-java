package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a tax return group and its current status. */
public final class TaxReturnGroup {
    private final String code;
    private String label;
    private final int bookingDate;
    private int graceDays;
    private final boolean archived;
    private final String country;
    private int updatedAt;
    private final int endsAt;
    private final Map<String, String> attributes;
    private final int tenorDays;
    private TaxReturnGroupStatus status;

    public TaxReturnGroup(
            String code,
            String label,
            int bookingDate,
            int graceDays,
            boolean archived,
            String country,
            int updatedAt,
            int endsAt,
            Map<String, String> attributes,
            int tenorDays,
            TaxReturnGroupStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.graceDays = graceDays;
        this.archived = archived;
        this.country = country;
        this.updatedAt = updatedAt;
        this.endsAt = endsAt;
        this.attributes = attributes;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCountry() {
        return country;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public TaxReturnGroupStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnGroupStatus status) {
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

    public boolean canMoveTo(TaxReturnGroupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "tax return group", code);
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
        return Math.round(((double) updatedAt + (double) graceDays) * 100.0) / 100.0;
    }

    public TaxReturnGroup copy() {
        return new TaxReturnGroup(
                code,
                label,
                bookingDate,
                graceDays,
                archived,
                country,
                updatedAt,
                endsAt,
                attributes,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
