package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A nexus preference. Its code is unique within a tenant. */
public final class NexusPreference {
    private final String code;
    private final String label;
    private final int quantity;
    private final boolean archived;
    private final double threshold;
    private int revision;
    private final Map<String, String> attributes;
    private final double discount;
    private int startsAt;
    private final String name;
    private final int updatedAt;
    private NexusPreferenceStatus status;

    public NexusPreference(
            String code,
            String label,
            int quantity,
            boolean archived,
            double threshold,
            int revision,
            Map<String, String> attributes,
            double discount,
            int startsAt,
            String name,
            int updatedAt,
            NexusPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.archived = archived;
        this.threshold = threshold;
        this.revision = revision;
        this.attributes = attributes;
        this.discount = discount;
        this.startsAt = startsAt;
        this.name = name;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getDiscount() {
        return discount;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getName() {
        return name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public NexusPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(NexusPreferenceStatus status) {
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

    public boolean canMoveTo(NexusPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == NexusPreferenceStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == NexusPreferenceStatus.SUSPENDED || next == NexusPreferenceStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == NexusPreferenceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(NexusPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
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
        return Math.round((threshold - (double) updatedAt) * 100.0) / 100.0;
    }

    public NexusPreference copy() {
        return new NexusPreference(
                code,
                label,
                quantity,
                archived,
                threshold,
                revision,
                attributes,
                discount,
                startsAt,
                name,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
