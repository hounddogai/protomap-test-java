package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.text.Text;

/** The record of a receipt preference and its current status. */
public final class ReceiptPreference {
    private String code;
    private String title;
    private int durationMinutes;
    private int createdAt;
    private final double cost;
    private String description;
    private final String timezone;
    private final String contactEmail;
    private final String entityCode;
    private final boolean pinned;
    private ReceiptPreferenceStatus status;

    public ReceiptPreference(
            String code,
            String title,
            int durationMinutes,
            int createdAt,
            double cost,
            String description,
            String timezone,
            String contactEmail,
            String entityCode,
            boolean pinned,
            ReceiptPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.cost = cost;
        this.description = description;
        this.timezone = timezone;
        this.contactEmail = contactEmail;
        this.entityCode = entityCode;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCost() {
        return cost;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ReceiptPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptPreferenceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReceiptPreferenceStatus.GRANTED;
            }
            case GRANTED -> {
                return next == ReceiptPreferenceStatus.REVOKED || next == ReceiptPreferenceStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReceiptPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "receipt preference", code);
    }

    public double effectiveValue() {
        return Math.round((cost + (double) durationMinutes) * 100.0) / 100.0;
    }

    public ReceiptPreference copy() {
        return new ReceiptPreference(
                code,
                title,
                durationMinutes,
                createdAt,
                cost,
                description,
                timezone,
                contactEmail,
                entityCode,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
