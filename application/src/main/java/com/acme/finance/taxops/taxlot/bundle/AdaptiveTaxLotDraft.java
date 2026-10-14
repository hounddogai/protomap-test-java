package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.text.Text;

/** One adaptive tax lot draft, with what the planners need to act on it. */
public final class AdaptiveTaxLotDraft {
    private final String code;
    private final String title;
    private final double threshold;
    private final String notes;
    private final double margin;
    private final int windowDays;
    private final String timezone;
    private final String region;
    private AdaptiveTaxLotDraftStatus status;

    public AdaptiveTaxLotDraft(
            String code,
            String title,
            double threshold,
            String notes,
            double margin,
            int windowDays,
            String timezone,
            String region,
            AdaptiveTaxLotDraftStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.notes = notes;
        this.margin = margin;
        this.windowDays = windowDays;
        this.timezone = timezone;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getNotes() {
        return notes;
    }

    public double getMargin() {
        return margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getRegion() {
        return region;
    }

    public AdaptiveTaxLotDraftStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveTaxLotDraftStatus status) {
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

    public boolean canMoveTo(AdaptiveTaxLotDraftStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == AdaptiveTaxLotDraftStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveTaxLotDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive tax lot draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedExposure() {
        return Math.round(margin * threshold * 100.0) / 100.0;
    }

    public AdaptiveTaxLotDraft copy() {
        return new AdaptiveTaxLotDraft(code, title, threshold, notes, margin, windowDays, timezone, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
