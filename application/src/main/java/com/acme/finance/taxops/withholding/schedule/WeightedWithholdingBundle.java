package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a weighted withholding bundle and its current status. */
public final class WeightedWithholdingBundle {
    private final String code;
    private final String name;
    private final double fxRate;
    private final String notes;
    private String channel;
    private double exposure;
    private final String region;
    private final boolean approved;
    private final boolean visible;
    private WeightedWithholdingBundleStatus status;

    public WeightedWithholdingBundle(
            String code,
            String name,
            double fxRate,
            String notes,
            String channel,
            double exposure,
            String region,
            boolean approved,
            boolean visible,
            WeightedWithholdingBundleStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.notes = notes;
        this.channel = channel;
        this.exposure = exposure;
        this.region = region;
        this.approved = approved;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getNotes() {
        return notes;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getRegion() {
        return region;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isVisible() {
        return visible;
    }

    public WeightedWithholdingBundleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedWithholdingBundleStatus status) {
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

    public boolean canMoveTo(WeightedWithholdingBundleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedWithholdingBundleStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == WeightedWithholdingBundleStatus.CLOSED;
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

    public void moveTo(WeightedWithholdingBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted withholding bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((exposure + fxRate) * 100.0) / 100.0;
    }

    public WeightedWithholdingBundle copy() {
        return new WeightedWithholdingBundle(
                code,
                name,
                fxRate,
                notes,
                channel,
                exposure,
                region,
                approved,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
