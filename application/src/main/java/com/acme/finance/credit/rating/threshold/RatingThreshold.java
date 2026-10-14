package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a rating threshold and its current status. */
public final class RatingThreshold {
    private String code;
    private final String name;
    private int revision;
    private double threshold;
    private final boolean archived;
    private final String country;
    private final double minimum;
    private RatingThresholdStatus status;

    public RatingThreshold(
            String code,
            String name,
            int revision,
            double threshold,
            boolean archived,
            String country,
            double minimum,
            RatingThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.threshold = threshold;
        this.archived = archived;
        this.country = country;
        this.minimum = minimum;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCountry() {
        return country;
    }

    public double getMinimum() {
        return minimum;
    }

    public RatingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(RatingThresholdStatus status) {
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

    public boolean canMoveTo(RatingThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RatingThresholdStatus.REJECTED || next == RatingThresholdStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "rating threshold", code);
    }

    public double adjustedExposure() {
        return Math.round((threshold + (double) revision) * 100.0) / 100.0;
    }

    public RatingThreshold copy() {
        return new RatingThreshold(code, name, revision, threshold, archived, country, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
