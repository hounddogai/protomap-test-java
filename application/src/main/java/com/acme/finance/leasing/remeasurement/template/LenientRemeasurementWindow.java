package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.text.Text;

/** The record of a lenient remeasurement window and its current status. */
public final class LenientRemeasurementWindow {
    private String code;
    private String name;
    private int revision;
    private String title;
    private final String reviewer;
    private final String channel;
    private final String locale;
    private LenientRemeasurementWindowStatus status;

    public LenientRemeasurementWindow(
            String code,
            String name,
            int revision,
            String title,
            String reviewer,
            String channel,
            String locale,
            LenientRemeasurementWindowStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.title = title;
        this.reviewer = reviewer;
        this.channel = channel;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getChannel() {
        return channel;
    }

    public String getLocale() {
        return locale;
    }

    public LenientRemeasurementWindowStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRemeasurementWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientRemeasurementWindowStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LenientRemeasurementWindowStatus.REJECTED;
            }
            case REJECTED -> {
                return next == LenientRemeasurementWindowStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LenientRemeasurementWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient remeasurement window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public LenientRemeasurementWindow copy() {
        return new LenientRemeasurementWindow(code, name, revision, title, reviewer, channel, locale, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
