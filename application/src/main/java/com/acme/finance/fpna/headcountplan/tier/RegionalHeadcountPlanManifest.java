package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.text.Text;

/** One regional headcount plan manifest, with what the planners need to act on it. */
public final class RegionalHeadcountPlanManifest {
    private String code;
    private String title;
    private int createdAt;
    private final double threshold;
    private double score;
    private final int priority;
    private final int windowDays;
    private final double minimum;
    private final int expiresAt;
    private RegionalHeadcountPlanManifestStatus status;

    public RegionalHeadcountPlanManifest(
            String code,
            String title,
            int createdAt,
            double threshold,
            double score,
            int priority,
            int windowDays,
            double minimum,
            int expiresAt,
            RegionalHeadcountPlanManifestStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.threshold = threshold;
        this.score = score;
        this.priority = priority;
        this.windowDays = windowDays;
        this.minimum = minimum;
        this.expiresAt = expiresAt;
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

    public void setTitle(String title) {
        this.title = title;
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

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getPriority() {
        return priority;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public RegionalHeadcountPlanManifestStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalHeadcountPlanManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalHeadcountPlanManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RegionalHeadcountPlanManifestStatus.PENDING || next == RegionalHeadcountPlanManifestStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == RegionalHeadcountPlanManifestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RegionalHeadcountPlanManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional headcount plan manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional headcount plan manifest", code);
    }

    public double weightedVolume() {
        return Math.round(((double) priority - (double) windowDays) * 100.0) / 100.0;
    }

    public RegionalHeadcountPlanManifest copy() {
        return new RegionalHeadcountPlanManifest(
                code,
                title,
                createdAt,
                threshold,
                score,
                priority,
                windowDays,
                minimum,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
