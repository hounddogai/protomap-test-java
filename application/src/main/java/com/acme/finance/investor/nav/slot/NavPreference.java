package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A nav preference as the nav team keeps it. */
public final class NavPreference {
    private final String code;
    private String label;
    private String entityCode;
    private final String notes;
    private final int durationMinutes;
    private final Map<String, String> attributes;
    private double margin;
    private final int windowDays;
    private int revision;
    private NavPreferenceStatus status;

    public NavPreference(
            String code,
            String label,
            String entityCode,
            String notes,
            int durationMinutes,
            Map<String, String> attributes,
            double margin,
            int windowDays,
            int revision,
            NavPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.notes = notes;
        this.durationMinutes = durationMinutes;
        this.attributes = attributes;
        this.margin = margin;
        this.windowDays = windowDays;
        this.revision = revision;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getNotes() {
        return notes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public NavPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(NavPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavPreferenceStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == NavPreferenceStatus.RESOLVED || next == NavPreferenceStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == NavPreferenceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(NavPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double projectedVolume() {
        return Math.round((margin - (double) revision) * 100.0) / 100.0;
    }

    public NavPreference copy() {
        return new NavPreference(
                code,
                label,
                entityCode,
                notes,
                durationMinutes,
                attributes,
                margin,
                windowDays,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
