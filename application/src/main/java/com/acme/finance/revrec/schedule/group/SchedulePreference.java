package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One schedule preference, with what the planners need to act on it. */
public final class SchedulePreference {
    private String code;
    private final String title;
    private final double fxRate;
    private final String contactEmail;
    private String region;
    private final boolean active;
    private final String label;
    private final List<String> tags;
    private int priority;
    private SchedulePreferenceStatus status;

    public SchedulePreference(
            String code,
            String title,
            double fxRate,
            String contactEmail,
            String region,
            boolean active,
            String label,
            List<String> tags,
            int priority,
            SchedulePreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.contactEmail = contactEmail;
        this.region = region;
        this.active = active;
        this.label = label;
        this.tags = tags;
        this.priority = priority;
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

    public double getFxRate() {
        return fxRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public boolean isActive() {
        return active;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public SchedulePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(SchedulePreferenceStatus status) {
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

    public boolean canMoveTo(SchedulePreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SchedulePreferenceStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == SchedulePreferenceStatus.CANCELLED;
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

    public void moveTo(SchedulePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedTotal() {
        return Math.round(((double) priority + fxRate) * 100.0) / 100.0;
    }

    public SchedulePreference copy() {
        return new SchedulePreference(code, title, fxRate, contactEmail, region, active, label, tags, priority, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
