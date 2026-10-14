package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;

/** One nav profile, with what the planners need to act on it. */
public final class NavProfile {
    private final String code;
    private String label;
    private final boolean archived;
    private String country;
    private final int durationMinutes;
    private final int priority;
    private final double ceiling;
    private String category;
    private NavProfileStatus status;

    public NavProfile(
            String code,
            String label,
            boolean archived,
            String country,
            int durationMinutes,
            int priority,
            double ceiling,
            String category,
            NavProfileStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.country = country;
        this.durationMinutes = durationMinutes;
        this.priority = priority;
        this.ceiling = ceiling;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getPriority() {
        return priority;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public NavProfileStatus getStatus() {
        return status;
    }

    public void setStatus(NavProfileStatus status) {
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

    public boolean canMoveTo(NavProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == NavProfileStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == NavProfileStatus.SUSPENDED || next == NavProfileStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == NavProfileStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(NavProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round(((double) durationMinutes - (double) priority) * 100.0) / 100.0;
    }

    public NavProfile copy() {
        return new NavProfile(code, label, archived, country, durationMinutes, priority, ceiling, category, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
