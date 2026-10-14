package com.acme.finance.revrec.billing.slot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a billing notice and its current status. */
public final class BillingNotice {
    private final String code;
    private final String title;
    private final Map<String, String> attributes;
    private final String label;
    private int batchSize;
    private final String entityCode;
    private final String description;
    private final boolean archived;
    private final int capacity;
    private final double minimum;
    private BillingNoticeStatus status;

    public BillingNotice(
            String code,
            String title,
            Map<String, String> attributes,
            String label,
            int batchSize,
            String entityCode,
            String description,
            boolean archived,
            int capacity,
            double minimum,
            BillingNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.label = label;
        this.batchSize = batchSize;
        this.entityCode = entityCode;
        this.description = description;
        this.archived = archived;
        this.capacity = capacity;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getDescription() {
        return description;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMinimum() {
        return minimum;
    }

    public BillingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(BillingNoticeStatus status) {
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

    public boolean canMoveTo(BillingNoticeStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BillingNoticeStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == BillingNoticeStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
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

    public double effectiveExposure() {
        return Math.round(((double) batchSize - minimum) * 100.0) / 100.0;
    }

    public BillingNotice copy() {
        return new BillingNotice(
                code,
                title,
                attributes,
                label,
                batchSize,
                entityCode,
                description,
                archived,
                capacity,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
