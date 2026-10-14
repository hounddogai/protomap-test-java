package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.text.Text;

/** A primary nav draft. Its code is unique within a tenant. */
public final class PrimaryNavDraft {
    private final String code;
    private final String title;
    private final int limit;
    private int expiresAt;
    private final int createdAt;
    private final boolean archived;
    private String label;
    private final boolean visible;
    private final int updatedAt;
    private final int valueDate;
    private PrimaryNavDraftStatus status;

    public PrimaryNavDraft(
            String code,
            String title,
            int limit,
            int expiresAt,
            int createdAt,
            boolean archived,
            String label,
            boolean visible,
            int updatedAt,
            int valueDate,
            PrimaryNavDraftStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.archived = archived;
        this.label = label;
        this.visible = visible;
        this.updatedAt = updatedAt;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PrimaryNavDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryNavDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryNavDraftStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PrimaryNavDraftStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryNavDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary nav draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveValue() {
        return Math.round((double) createdAt * (double) valueDate * 100.0) / 100.0;
    }

    public PrimaryNavDraft copy() {
        return new PrimaryNavDraft(
                code,
                title,
                limit,
                expiresAt,
                createdAt,
                archived,
                label,
                visible,
                updatedAt,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
