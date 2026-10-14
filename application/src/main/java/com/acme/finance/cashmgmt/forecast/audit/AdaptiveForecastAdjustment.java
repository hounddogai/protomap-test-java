package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.text.Text;

/** One adaptive forecast adjustment, with what the planners need to act on it. */
public final class AdaptiveForecastAdjustment {
    private final String code;
    private final String title;
    private String summary;
    private int startsAt;
    private final String externalRef;
    private final boolean archived;
    private final String description;
    private final double minimum;
    private final String notes;
    private int updatedAt;
    private final String ownerId;
    private AdaptiveForecastAdjustmentStatus status;

    public AdaptiveForecastAdjustment(
            String code,
            String title,
            String summary,
            int startsAt,
            String externalRef,
            boolean archived,
            String description,
            double minimum,
            String notes,
            int updatedAt,
            String ownerId,
            AdaptiveForecastAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.startsAt = startsAt;
        this.externalRef = externalRef;
        this.archived = archived;
        this.description = description;
        this.minimum = minimum;
        this.notes = notes;
        this.updatedAt = updatedAt;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getDescription() {
        return description;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getNotes() {
        return notes;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public AdaptiveForecastAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveForecastAdjustmentStatus status) {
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

    public boolean canMoveTo(AdaptiveForecastAdjustmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == AdaptiveForecastAdjustmentStatus.FAILED;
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

    public void moveTo(AdaptiveForecastAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive forecast adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "adaptive forecast adjustment", code);
    }

    public double weightedExposure() {
        return Math.round(minimum * (double) updatedAt * 100.0) / 100.0;
    }

    public AdaptiveForecastAdjustment copy() {
        return new AdaptiveForecastAdjustment(
                code,
                title,
                summary,
                startsAt,
                externalRef,
                archived,
                description,
                minimum,
                notes,
                updatedAt,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
