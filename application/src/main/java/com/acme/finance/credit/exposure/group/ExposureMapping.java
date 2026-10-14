package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.text.Text;

/** The record of a exposure mapping and its current status. */
public final class ExposureMapping {
    private final String code;
    private String title;
    private String description;
    private String locale;
    private final boolean archived;
    private final int priority;
    private final String phone;
    private int endsAt;
    private ExposureMappingStatus status;

    public ExposureMapping(
            String code,
            String title,
            String description,
            String locale,
            boolean archived,
            int priority,
            String phone,
            int endsAt,
            ExposureMappingStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.locale = locale;
        this.archived = archived;
        this.priority = priority;
        this.phone = phone;
        this.endsAt = endsAt;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getPriority() {
        return priority;
    }

    public String getPhone() {
        return phone;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public ExposureMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureMappingStatus status) {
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

    public boolean canMoveTo(ExposureMappingStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ExposureMappingStatus.PUBLISHED || next == ExposureMappingStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ExposureMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedValue() {
        return Math.round(((double) priority - (double) endsAt) * 100.0) / 100.0;
    }

    public ExposureMapping copy() {
        return new ExposureMapping(code, title, description, locale, archived, priority, phone, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
