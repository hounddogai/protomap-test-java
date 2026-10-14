package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a policy breach record and its current status. */
public final class PolicyBreachRecord {
    private final String code;
    private String label;
    private final boolean archived;
    private final Map<String, String> attributes;
    private double ceiling;
    private final boolean active;
    private String ownerId;
    private PolicyBreachRecordStatus status;

    public PolicyBreachRecord(
            String code,
            String label,
            boolean archived,
            Map<String, String> attributes,
            double ceiling,
            boolean active,
            String ownerId,
            PolicyBreachRecordStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.attributes = attributes;
        this.ceiling = ceiling;
        this.active = active;
        this.ownerId = ownerId;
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

    public boolean isArchived() {
        return archived;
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

    public boolean isActive() {
        return active;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public PolicyBreachRecordStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachRecordStatus status) {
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

    public boolean canMoveTo(PolicyBreachRecordStatus next) {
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
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PolicyBreachRecordStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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

    public PolicyBreachRecord copy() {
        return new PolicyBreachRecord(code, label, archived, attributes, ceiling, active, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
