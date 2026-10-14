package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.text.Text;

/** The record of a primary tax lot threshold and its current status. */
public final class PrimaryTaxLotThreshold {
    private String code;
    private String title;
    private final int capacity;
    private int endsAt;
    private final int retries;
    private String channel;
    private final double cost;
    private String country;
    private final double exposure;
    private final String segment;
    private PrimaryTaxLotThresholdStatus status;

    public PrimaryTaxLotThreshold(
            String code,
            String title,
            int capacity,
            int endsAt,
            int retries,
            String channel,
            double cost,
            String country,
            double exposure,
            String segment,
            PrimaryTaxLotThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.endsAt = endsAt;
        this.retries = retries;
        this.channel = channel;
        this.cost = cost;
        this.country = country;
        this.exposure = exposure;
        this.segment = segment;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getRetries() {
        return retries;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getCost() {
        return cost;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getExposure() {
        return exposure;
    }

    public String getSegment() {
        return segment;
    }

    public PrimaryTaxLotThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryTaxLotThresholdStatus status) {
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

    public boolean canMoveTo(PrimaryTaxLotThresholdStatus next) {
        switch (status) {
            case NEW -> {
                return next == PrimaryTaxLotThresholdStatus.QUEUED;
            }
            case QUEUED -> {
                return next == PrimaryTaxLotThresholdStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PrimaryTaxLotThresholdStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryTaxLotThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary tax lot threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) retries + (double) capacity) * 100.0) / 100.0;
    }

    public PrimaryTaxLotThreshold copy() {
        return new PrimaryTaxLotThreshold(
                code,
                title,
                capacity,
                endsAt,
                retries,
                channel,
                cost,
                country,
                exposure,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
