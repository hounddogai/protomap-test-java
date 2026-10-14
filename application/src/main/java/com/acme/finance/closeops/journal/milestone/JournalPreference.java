package com.acme.finance.closeops.journal.milestone;

import com.acme.finance.kit.text.Text;

/** A journal preference. Its code is unique within a tenant. */
public final class JournalPreference {
    private String code;
    private String label;
    private String region;
    private int expiresAt;
    private final String notes;
    private final String ownerId;
    private JournalPreferenceStatus status;

    public JournalPreference(
            String code,
            String label,
            String region,
            int expiresAt,
            String notes,
            String ownerId,
            JournalPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.expiresAt = expiresAt;
        this.notes = notes;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getNotes() {
        return notes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public JournalPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(JournalPreferenceStatus status) {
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

    public boolean canMoveTo(JournalPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == JournalPreferenceStatus.SUSPENDED || next == JournalPreferenceStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(JournalPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public JournalPreference copy() {
        return new JournalPreference(code, label, region, expiresAt, notes, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
