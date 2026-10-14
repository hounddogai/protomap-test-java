package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One seasonal withholding bundle, with what the planners need to act on it. */
public final class SeasonalWithholdingBundle {
    private final String code;
    private final String title;
    private final double maximum;
    private int startsAt;
    private final Map<String, String> attributes;
    private String summary;
    private final boolean active;
    private int tenorDays;
    private SeasonalWithholdingBundleStatus status;

    public SeasonalWithholdingBundle(
            String code,
            String title,
            double maximum,
            int startsAt,
            Map<String, String> attributes,
            String summary,
            boolean active,
            int tenorDays,
            SeasonalWithholdingBundleStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.startsAt = startsAt;
        this.attributes = attributes;
        this.summary = summary;
        this.active = active;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public boolean isActive() {
        return active;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public SeasonalWithholdingBundleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalWithholdingBundleStatus status) {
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

    public boolean canMoveTo(SeasonalWithholdingBundleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SeasonalWithholdingBundleStatus.READY;
            }
            case WARMING -> {
                return next == SeasonalWithholdingBundleStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == SeasonalWithholdingBundleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalWithholdingBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal withholding bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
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

    public double weightedValue() {
        return Math.round(((double) startsAt - (double) tenorDays) * 100.0) / 100.0;
    }

    public SeasonalWithholdingBundle copy() {
        return new SeasonalWithholdingBundle(
                code,
                title,
                maximum,
                startsAt,
                attributes,
                summary,
                active,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
