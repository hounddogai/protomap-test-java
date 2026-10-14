package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.text.Text;

/** A standalone price bundle as the standalone price team keeps it. */
public final class StandalonePriceBundle {
    private String code;
    private String title;
    private final int capacity;
    private final boolean archived;
    private final String checksum;
    private final String region;
    private final double margin;
    private final double approvalLimit;
    private double rate;
    private StandalonePriceBundleStatus status;

    public StandalonePriceBundle(
            String code,
            String title,
            int capacity,
            boolean archived,
            String checksum,
            String region,
            double margin,
            double approvalLimit,
            double rate,
            StandalonePriceBundleStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.archived = archived;
        this.checksum = checksum;
        this.region = region;
        this.margin = margin;
        this.approvalLimit = approvalLimit;
        this.rate = rate;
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

    public int getCapacity() {
        return capacity;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getRegion() {
        return region;
    }

    public double getMargin() {
        return margin;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public StandalonePriceBundleStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceBundleStatus status) {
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

    public boolean canMoveTo(StandalonePriceBundleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == StandalonePriceBundleStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "standalone price bundle", code);
    }

    public double weightedTotal() {
        return Math.round(((double) capacity + rate) * 100.0) / 100.0;
    }

    public StandalonePriceBundle copy() {
        return new StandalonePriceBundle(
                code,
                title,
                capacity,
                archived,
                checksum,
                region,
                margin,
                approvalLimit,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
