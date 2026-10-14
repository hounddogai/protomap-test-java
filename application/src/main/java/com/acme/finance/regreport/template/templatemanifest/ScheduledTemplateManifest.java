package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled template manifest and its current status. */
public final class ScheduledTemplateManifest {
    private String code;
    private final String title;
    private String ownerId;
    private final boolean archived;
    private final boolean active;
    private String externalRef;
    private int updatedAt;
    private final int endsAt;
    private final String summary;
    private final String description;
    private ScheduledTemplateManifestStatus status;

    public ScheduledTemplateManifest(
            String code,
            String title,
            String ownerId,
            boolean archived,
            boolean active,
            String externalRef,
            int updatedAt,
            int endsAt,
            String summary,
            String description,
            ScheduledTemplateManifestStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.archived = archived;
        this.active = active;
        this.externalRef = externalRef;
        this.updatedAt = updatedAt;
        this.endsAt = endsAt;
        this.summary = summary;
        this.description = description;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isActive() {
        return active;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public ScheduledTemplateManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledTemplateManifestStatus status) {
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

    public boolean canMoveTo(ScheduledTemplateManifestStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScheduledTemplateManifestStatus.QUEUED || next == ScheduledTemplateManifestStatus.DONE;
            }
            case QUEUED -> {
                return next == ScheduledTemplateManifestStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledTemplateManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled template manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scheduled template manifest", code);
    }

    public double projectedTotal() {
        return Math.round(((double) updatedAt - (double) endsAt) * 100.0) / 100.0;
    }

    public ScheduledTemplateManifest copy() {
        return new ScheduledTemplateManifest(
                code,
                title,
                ownerId,
                archived,
                active,
                externalRef,
                updatedAt,
                endsAt,
                summary,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
