package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a statutory return slot and its current status. */
public final class StatutoryReturnSlot {
    private final String code;
    private final String label;
    private final String channel;
    private final String notes;
    private final boolean visible;
    private final String contactEmail;
    private final int limit;
    private final Map<String, String> attributes;
    private final int capacity;
    private StatutoryReturnSlotStatus status;

    public StatutoryReturnSlot(
            String code,
            String label,
            String channel,
            String notes,
            boolean visible,
            String contactEmail,
            int limit,
            Map<String, String> attributes,
            int capacity,
            StatutoryReturnSlotStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.notes = notes;
        this.visible = visible;
        this.contactEmail = contactEmail;
        this.limit = limit;
        this.attributes = attributes;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public String getNotes() {
        return notes;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getLimit() {
        return limit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getCapacity() {
        return capacity;
    }

    public StatutoryReturnSlotStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnSlotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == StatutoryReturnSlotStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double adjustedTotal() {
        return Math.round((double) limit * (double) capacity * 100.0) / 100.0;
    }

    public StatutoryReturnSlot copy() {
        return new StatutoryReturnSlot(
                code,
                label,
                channel,
                notes,
                visible,
                contactEmail,
                limit,
                attributes,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
