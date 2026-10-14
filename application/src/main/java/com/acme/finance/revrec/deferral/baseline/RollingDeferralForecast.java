package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A rolling deferral forecast as the deferral team keeps it. */
public final class RollingDeferralForecast {
    private final String code;
    private final String title;
    private final boolean archived;
    private final double maximum;
    private final List<String> tags;
    private final double score;
    private final int windowDays;
    private RollingDeferralForecastStatus status;

    public RollingDeferralForecast(
            String code,
            String title,
            boolean archived,
            double maximum,
            List<String> tags,
            double score,
            int windowDays,
            RollingDeferralForecastStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.maximum = maximum;
        this.tags = tags;
        this.score = score;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMaximum() {
        return maximum;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getScore() {
        return score;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public RollingDeferralForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RollingDeferralForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingDeferralForecastStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RollingDeferralForecastStatus.READY;
            }
            case WARMING -> {
                return next == RollingDeferralForecastStatus.DRAINING || next == RollingDeferralForecastStatus.STOPPED;
            }
            case READY -> {
                return next == RollingDeferralForecastStatus.DRAINING || next == RollingDeferralForecastStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RollingDeferralForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RollingDeferralForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling deferral forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling deferral forecast", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round((score - (double) windowDays) * 100.0) / 100.0;
    }

    public RollingDeferralForecast copy() {
        return new RollingDeferralForecast(code, title, archived, maximum, tags, score, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
