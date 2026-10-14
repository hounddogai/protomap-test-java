package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One submission reservation, with what the planners need to act on it. */
public final class SubmissionReservation {
    private final String code;
    private String name;
    private String description;
    private String contactEmail;
    private final String category;
    private final String segment;
    private final int windowDays;
    private final String reviewer;
    private final Map<String, String> attributes;
    private final String notes;
    private final String locale;
    private SubmissionReservationStatus status;

    public SubmissionReservation(
            String code,
            String name,
            String description,
            String contactEmail,
            String category,
            String segment,
            int windowDays,
            String reviewer,
            Map<String, String> attributes,
            String notes,
            String locale,
            SubmissionReservationStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.contactEmail = contactEmail;
        this.category = category;
        this.segment = segment;
        this.windowDays = windowDays;
        this.reviewer = reviewer;
        this.attributes = attributes;
        this.notes = notes;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCategory() {
        return category;
    }

    public String getSegment() {
        return segment;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getNotes() {
        return notes;
    }

    public String getLocale() {
        return locale;
    }

    public SubmissionReservationStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == SubmissionReservationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SubmissionReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public double measuredValue() {
        return (double) windowDays;
    }

    public SubmissionReservation copy() {
        return new SubmissionReservation(
                code,
                name,
                description,
                contactEmail,
                category,
                segment,
                windowDays,
                reviewer,
                attributes,
                notes,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
