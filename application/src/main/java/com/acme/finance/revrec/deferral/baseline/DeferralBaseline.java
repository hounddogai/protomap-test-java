package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a deferral baseline and its current status. */
public final class DeferralBaseline {
    private final String code;
    private final String name;
    private int startsAt;
    private int revision;
    private final boolean visible;
    private final String timezone;
    private DeferralBaselineStatus status;

    public DeferralBaseline(
            String code,
            String name,
            int startsAt,
            int revision,
            boolean visible,
            String timezone,
            DeferralBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.revision = revision;
        this.visible = visible;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getTimezone() {
        return timezone;
    }

    public DeferralBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralBaselineStatus status) {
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

    public boolean canMoveTo(DeferralBaselineStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == DeferralBaselineStatus.FAILED;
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
                return next == DeferralBaselineStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DeferralBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) revision + (double) startsAt) * 100.0) / 100.0;
    }

    public DeferralBaseline copy() {
        return new DeferralBaseline(code, name, startsAt, revision, visible, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
