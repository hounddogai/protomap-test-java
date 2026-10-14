package com.acme.finance.taxops.nexus.plan;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a nexus mapping and its current status. */
public final class NexusMapping {
    private final String code;
    private final String label;
    private final int graceDays;
    private final double maximum;
    private final boolean pinned;
    private final Map<String, String> attributes;
    private final int retries;
    private NexusMappingStatus status;

    public NexusMapping(
            String code,
            String label,
            int graceDays,
            double maximum,
            boolean pinned,
            Map<String, String> attributes,
            int retries,
            NexusMappingStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.maximum = maximum;
        this.pinned = pinned;
        this.attributes = attributes;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getRetries() {
        return retries;
    }

    public NexusMappingStatus getStatus() {
        return status;
    }

    public void setStatus(NexusMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusMappingStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == NexusMappingStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == NexusMappingStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(NexusMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus mapping %s cannot move from %s to %s", code, status, next));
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

    public double netExposure() {
        return Math.round(((double) retries - maximum) * 100.0) / 100.0;
    }

    public NexusMapping copy() {
        return new NexusMapping(code, label, graceDays, maximum, pinned, attributes, retries, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
