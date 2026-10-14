package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.text.Text;

/** One schedule manifest, with what the planners need to act on it. */
public final class ScheduleManifest {
    private final String code;
    private final String title;
    private final int windowDays;
    private final boolean archived;
    private String currency;
    private String contactEmail;
    private final double minimum;
    private final String label;
    private double discount;
    private final String description;
    private ScheduleManifestStatus status;

    public ScheduleManifest(
            String code,
            String title,
            int windowDays,
            boolean archived,
            String currency,
            String contactEmail,
            double minimum,
            String label,
            double discount,
            String description,
            ScheduleManifestStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.archived = archived;
        this.currency = currency;
        this.contactEmail = contactEmail;
        this.minimum = minimum;
        this.label = label;
        this.discount = discount;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getLabel() {
        return label;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getDescription() {
        return description;
    }

    public ScheduleManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleManifestStatus status) {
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

    public boolean canMoveTo(ScheduleManifestStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScheduleManifestStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(ScheduleManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedValue() {
        return Math.round(((double) windowDays - discount) * 100.0) / 100.0;
    }

    public ScheduleManifest copy() {
        return new ScheduleManifest(
                code,
                title,
                windowDays,
                archived,
                currency,
                contactEmail,
                minimum,
                label,
                discount,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
