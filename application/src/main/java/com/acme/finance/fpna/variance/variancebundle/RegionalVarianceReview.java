package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.text.Text;

/** A regional variance review. Its code is unique within a tenant. */
public final class RegionalVarianceReview {
    private final String code;
    private final String name;
    private final boolean visible;
    private final String segment;
    private final int windowDays;
    private final String timezone;
    private final boolean archived;
    private final String currency;
    private int startsAt;
    private RegionalVarianceReviewStatus status;

    public RegionalVarianceReview(
            String code,
            String name,
            boolean visible,
            String segment,
            int windowDays,
            String timezone,
            boolean archived,
            String currency,
            int startsAt,
            RegionalVarianceReviewStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.segment = segment;
        this.windowDays = windowDays;
        this.timezone = timezone;
        this.archived = archived;
        this.currency = currency;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSegment() {
        return segment;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCurrency() {
        return currency;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public RegionalVarianceReviewStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalVarianceReviewStatus status) {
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

    public boolean canMoveTo(RegionalVarianceReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RegionalVarianceReviewStatus.IN_PROGRESS || next == RegionalVarianceReviewStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == RegionalVarianceReviewStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RegionalVarianceReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional variance review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netExposure() {
        return Math.round(((double) startsAt - (double) windowDays) * 100.0) / 100.0;
    }

    public RegionalVarianceReview copy() {
        return new RegionalVarianceReview(
                code,
                name,
                visible,
                segment,
                windowDays,
                timezone,
                archived,
                currency,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
