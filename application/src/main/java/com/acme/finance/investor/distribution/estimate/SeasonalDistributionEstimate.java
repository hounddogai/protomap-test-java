package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.text.Text;

/** A seasonal distribution estimate as the distribution team keeps it. */
public final class SeasonalDistributionEstimate {
    private final String code;
    private final String title;
    private final String contactEmail;
    private final double weight;
    private final boolean pinned;
    private final String checksum;
    private final String segment;
    private final double taxRate;
    private final int durationMinutes;
    private SeasonalDistributionEstimateStatus status;

    public SeasonalDistributionEstimate(
            String code,
            String title,
            String contactEmail,
            double weight,
            boolean pinned,
            String checksum,
            String segment,
            double taxRate,
            int durationMinutes,
            SeasonalDistributionEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.weight = weight;
        this.pinned = pinned;
        this.checksum = checksum;
        this.segment = segment;
        this.taxRate = taxRate;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getSegment() {
        return segment;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public SeasonalDistributionEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalDistributionEstimateStatus status) {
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

    public boolean canMoveTo(SeasonalDistributionEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SeasonalDistributionEstimateStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalDistributionEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal distribution estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedVolume() {
        return Math.round((taxRate + weight) * 100.0) / 100.0;
    }

    public SeasonalDistributionEstimate copy() {
        return new SeasonalDistributionEstimate(
                code,
                title,
                contactEmail,
                weight,
                pinned,
                checksum,
                segment,
                taxRate,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
