package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a filing profile and its current status. */
public final class FilingProfile {
    private String code;
    private final String title;
    private final String notes;
    private int revision;
    private int expiresAt;
    private final int updatedAt;
    private final boolean visible;
    private double score;
    private final Map<String, String> attributes;
    private final double minimum;
    private final double ceiling;
    private FilingProfileStatus status;

    public FilingProfile(
            String code,
            String title,
            String notes,
            int revision,
            int expiresAt,
            int updatedAt,
            boolean visible,
            double score,
            Map<String, String> attributes,
            double minimum,
            double ceiling,
            FilingProfileStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.revision = revision;
        this.expiresAt = expiresAt;
        this.updatedAt = updatedAt;
        this.visible = visible;
        this.score = score;
        this.attributes = attributes;
        this.minimum = minimum;
        this.ceiling = ceiling;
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

    public String getNotes() {
        return notes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public FilingProfileStatus getStatus() {
        return status;
    }

    public void setStatus(FilingProfileStatus status) {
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

    public boolean canMoveTo(FilingProfileStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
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

    public void moveTo(FilingProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "filing profile", code);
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

    public double adjustedValue() {
        return Math.round((ceiling + (double) revision) * 100.0) / 100.0;
    }

    public FilingProfile copy() {
        return new FilingProfile(
                code,
                title,
                notes,
                revision,
                expiresAt,
                updatedAt,
                visible,
                score,
                attributes,
                minimum,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
