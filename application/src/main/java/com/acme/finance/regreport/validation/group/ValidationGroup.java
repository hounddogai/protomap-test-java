package com.acme.finance.regreport.validation.group;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A validation group. Its code is unique within a tenant. */
public final class ValidationGroup {
    private final String code;
    private final String name;
    private final Map<String, String> attributes;
    private final double ceiling;
    private final boolean archived;
    private ValidationGroupStatus status;

    public ValidationGroup(
            String code,
            String name,
            Map<String, String> attributes,
            double ceiling,
            boolean archived,
            ValidationGroupStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.ceiling = ceiling;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isArchived() {
        return archived;
    }

    public ValidationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationGroupStatus status) {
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

    public boolean canMoveTo(ValidationGroupStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationGroupStatus.APPROVED || next == ValidationGroupStatus.REJECTED;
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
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

    public double measuredValue() {
        return ceiling;
    }

    public ValidationGroup copy() {
        return new ValidationGroup(code, name, attributes, ceiling, archived, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
