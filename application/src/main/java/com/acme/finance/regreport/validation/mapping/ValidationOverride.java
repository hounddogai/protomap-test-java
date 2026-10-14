package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A validation override. Its code is unique within a tenant. */
public final class ValidationOverride {
    private final String code;
    private final String name;
    private final int quantity;
    private final int bookingDate;
    private final Map<String, String> attributes;
    private ValidationOverrideStatus status;

    public ValidationOverride(
            String code,
            String name,
            int quantity,
            int bookingDate,
            Map<String, String> attributes,
            ValidationOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.bookingDate = bookingDate;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ValidationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationOverrideStatus status) {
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

    public boolean canMoveTo(ValidationOverrideStatus next) {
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
                    case PUBLISHED -> {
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

    public void moveTo(ValidationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public double netValue() {
        return Math.round(((double) bookingDate - (double) quantity) * 100.0) / 100.0;
    }

    public ValidationOverride copy() {
        return new ValidationOverride(code, name, quantity, bookingDate, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
