package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.text.Text;

/** A standalone price target as the standalone price team keeps it. */
public final class StandalonePriceTarget {
    private final String code;
    private final String title;
    private final int limit;
    private String region;
    private final double threshold;
    private int revision;
    private int durationMinutes;
    private final double maximum;
    private final double rate;
    private final String country;
    private final double approvalLimit;
    private StandalonePriceTargetStatus status;

    public StandalonePriceTarget(
            String code,
            String title,
            int limit,
            String region,
            double threshold,
            int revision,
            int durationMinutes,
            double maximum,
            double rate,
            String country,
            double approvalLimit,
            StandalonePriceTargetStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.region = region;
        this.threshold = threshold;
        this.revision = revision;
        this.durationMinutes = durationMinutes;
        this.maximum = maximum;
        this.rate = rate;
        this.country = country;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getRate() {
        return rate;
    }

    public String getCountry() {
        return country;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public StandalonePriceTargetStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePriceTargetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StandalonePriceTargetStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == StandalonePriceTargetStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == StandalonePriceTargetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "standalone price target", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) revision + (double) limit) * 100.0) / 100.0;
    }

    public StandalonePriceTarget copy() {
        return new StandalonePriceTarget(
                code,
                title,
                limit,
                region,
                threshold,
                revision,
                durationMinutes,
                maximum,
                rate,
                country,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
