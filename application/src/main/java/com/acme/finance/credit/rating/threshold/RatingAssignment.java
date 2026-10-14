package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.text.Text;

/** A rating assignment as the rating team keeps it. */
public final class RatingAssignment {
    private String code;
    private final String title;
    private int updatedAt;
    private final boolean pinned;
    private int revision;
    private final double fxRate;
    private double floorValue;
    private final String locale;
    private final double threshold;
    private RatingAssignmentStatus status;

    public RatingAssignment(
            String code,
            String title,
            int updatedAt,
            boolean pinned,
            int revision,
            double fxRate,
            double floorValue,
            String locale,
            double threshold,
            RatingAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.pinned = pinned;
        this.revision = revision;
        this.fxRate = fxRate;
        this.floorValue = floorValue;
        this.locale = locale;
        this.threshold = threshold;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getLocale() {
        return locale;
    }

    public double getThreshold() {
        return threshold;
    }

    public RatingAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(RatingAssignmentStatus status) {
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

    public boolean canMoveTo(RatingAssignmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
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
                return next == RatingAssignmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RatingAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedVolume() {
        return Math.round((threshold + fxRate) * 100.0) / 100.0;
    }

    public RatingAssignment copy() {
        return new RatingAssignment(
                code,
                title,
                updatedAt,
                pinned,
                revision,
                fxRate,
                floorValue,
                locale,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
