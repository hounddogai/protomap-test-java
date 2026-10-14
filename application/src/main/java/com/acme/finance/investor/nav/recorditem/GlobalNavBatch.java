package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.text.Text;

/** A global nav batch as the nav team keeps it. */
public final class GlobalNavBatch {
    private final String code;
    private final String title;
    private final String notes;
    private final String contactEmail;
    private final String category;
    private final double floorValue;
    private int revision;
    private final String timezone;
    private final String description;
    private final String locale;
    private GlobalNavBatchStatus status;

    public GlobalNavBatch(
            String code,
            String title,
            String notes,
            String contactEmail,
            String category,
            double floorValue,
            int revision,
            String timezone,
            String description,
            String locale,
            GlobalNavBatchStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.contactEmail = contactEmail;
        this.category = category;
        this.floorValue = floorValue;
        this.revision = revision;
        this.timezone = timezone;
        this.description = description;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getCategory() {
        return category;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getDescription() {
        return description;
    }

    public String getLocale() {
        return locale;
    }

    public GlobalNavBatchStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalNavBatchStatus status) {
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

    public boolean canMoveTo(GlobalNavBatchStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == GlobalNavBatchStatus.FAILED;
            }
            case RUNNING -> {
                return next == GlobalNavBatchStatus.DONE || next == GlobalNavBatchStatus.FAILED;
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

    public void moveTo(GlobalNavBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global nav batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "global nav batch", code);
    }

    public double netTotal() {
        return Math.round(((double) revision - floorValue) * 100.0) / 100.0;
    }

    public GlobalNavBatch copy() {
        return new GlobalNavBatch(
                code,
                title,
                notes,
                contactEmail,
                category,
                floorValue,
                revision,
                timezone,
                description,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
