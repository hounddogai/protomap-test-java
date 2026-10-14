package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A validation assignment as the validation team keeps it. */
public final class ValidationAssignment {
    private final String code;
    private final String name;
    private final String region;
    private final int sequence;
    private int expiresAt;
    private final Map<String, String> attributes;
    private final String entityCode;
    private ValidationAssignmentStatus status;

    public ValidationAssignment(
            String code,
            String name,
            String region,
            int sequence,
            int expiresAt,
            Map<String, String> attributes,
            String entityCode,
            ValidationAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.sequence = sequence;
        this.expiresAt = expiresAt;
        this.attributes = attributes;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public int getSequence() {
        return sequence;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public ValidationAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ValidationAssignmentStatus.REOPENED || next == ValidationAssignmentStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == ValidationAssignmentStatus.RESOLVED || next == ValidationAssignmentStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == ValidationAssignmentStatus.REOPENED || next == ValidationAssignmentStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double weightedValue() {
        return Math.round((double) expiresAt * (double) sequence * 100.0) / 100.0;
    }

    public ValidationAssignment copy() {
        return new ValidationAssignment(code, name, region, sequence, expiresAt, attributes, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
