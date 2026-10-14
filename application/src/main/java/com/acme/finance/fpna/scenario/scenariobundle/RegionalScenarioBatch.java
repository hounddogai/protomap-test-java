package com.acme.finance.fpna.scenario.scenariobundle;

import com.acme.finance.kit.text.Text;

/** The record of a regional scenario batch and its current status. */
public final class RegionalScenarioBatch {
    private final String code;
    private final String title;
    private final String channel;
    private final int graceDays;
    private int createdAt;
    private final double threshold;
    private int version;
    private final int revision;
    private RegionalScenarioBatchStatus status;

    public RegionalScenarioBatch(
            String code,
            String title,
            String channel,
            int graceDays,
            int createdAt,
            double threshold,
            int version,
            int revision,
            RegionalScenarioBatchStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.graceDays = graceDays;
        this.createdAt = createdAt;
        this.threshold = threshold;
        this.version = version;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChannel() {
        return channel;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getRevision() {
        return revision;
    }

    public RegionalScenarioBatchStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalScenarioBatchStatus status) {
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

    public boolean canMoveTo(RegionalScenarioBatchStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalScenarioBatchStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RegionalScenarioBatchStatus.REOPENED;
            }
            case REOPENED -> {
                return next == RegionalScenarioBatchStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RegionalScenarioBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional scenario batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "regional scenario batch", code);
    }

    public double projectedLoad() {
        return Math.round(threshold * (double) createdAt * 100.0) / 100.0;
    }

    public RegionalScenarioBatch copy() {
        return new RegionalScenarioBatch(
                code,
                title,
                channel,
                graceDays,
                createdAt,
                threshold,
                version,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
