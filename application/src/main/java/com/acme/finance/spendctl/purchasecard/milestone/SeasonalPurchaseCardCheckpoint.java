package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a seasonal purchase card checkpoint and its current status. */
public final class SeasonalPurchaseCardCheckpoint {
    private final String code;
    private String title;
    private final int quantity;
    private String contactEmail;
    private final boolean archived;
    private int endsAt;
    private final String externalRef;
    private final String channel;
    private final Map<String, String> attributes;
    private final int batchSize;
    private final String category;
    private SeasonalPurchaseCardCheckpointStatus status;

    public SeasonalPurchaseCardCheckpoint(
            String code,
            String title,
            int quantity,
            String contactEmail,
            boolean archived,
            int endsAt,
            String externalRef,
            String channel,
            Map<String, String> attributes,
            int batchSize,
            String category,
            SeasonalPurchaseCardCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.contactEmail = contactEmail;
        this.archived = archived;
        this.endsAt = endsAt;
        this.externalRef = externalRef;
        this.channel = channel;
        this.attributes = attributes;
        this.batchSize = batchSize;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getChannel() {
        return channel;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCategory() {
        return category;
    }

    public SeasonalPurchaseCardCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPurchaseCardCheckpointStatus status) {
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

    public boolean canMoveTo(SeasonalPurchaseCardCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                return next == SeasonalPurchaseCardCheckpointStatus.QUEUED || next == SeasonalPurchaseCardCheckpointStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == SeasonalPurchaseCardCheckpointStatus.DONE || next == SeasonalPurchaseCardCheckpointStatus.FAILED;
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

    public void moveTo(SeasonalPurchaseCardCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal purchase card checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "seasonal purchase card checkpoint", code);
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

    public double effectiveValue() {
        return Math.round(((double) batchSize - (double) quantity) * 100.0) / 100.0;
    }

    public SeasonalPurchaseCardCheckpoint copy() {
        return new SeasonalPurchaseCardCheckpoint(
                code,
                title,
                quantity,
                contactEmail,
                archived,
                endsAt,
                externalRef,
                channel,
                attributes,
                batchSize,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
