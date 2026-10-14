package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a global schedule notice and its current status. */
public final class GlobalScheduleNotice {
    private final String code;
    private String title;
    private final Map<String, String> attributes;
    private final double minimum;
    private int startsAt;
    private final double exposure;
    private String label;
    private GlobalScheduleNoticeStatus status;

    public GlobalScheduleNotice(
            String code,
            String title,
            Map<String, String> attributes,
            double minimum,
            int startsAt,
            double exposure,
            String label,
            GlobalScheduleNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.minimum = minimum;
        this.startsAt = startsAt;
        this.exposure = exposure;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getExposure() {
        return exposure;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public GlobalScheduleNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalScheduleNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalScheduleNoticeStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == GlobalScheduleNoticeStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalScheduleNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global schedule notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "global schedule notice", code);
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

    public double adjustedLoad() {
        return Math.round((minimum - (double) startsAt) * 100.0) / 100.0;
    }

    public GlobalScheduleNotice copy() {
        return new GlobalScheduleNotice(code, title, attributes, minimum, startsAt, exposure, label, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
