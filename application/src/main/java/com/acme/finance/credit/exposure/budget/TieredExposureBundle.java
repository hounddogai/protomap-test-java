package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.text.Text;

/** A tiered exposure bundle. Its code is unique within a tenant. */
public final class TieredExposureBundle {
    private final String code;
    private String name;
    private String channel;
    private String category;
    private final String segment;
    private final String costCenter;
    private int durationMinutes;
    private TieredExposureBundleStatus status;

    public TieredExposureBundle(
            String code,
            String name,
            String channel,
            String category,
            String segment,
            String costCenter,
            int durationMinutes,
            TieredExposureBundleStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.category = category;
        this.segment = segment;
        this.costCenter = costCenter;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSegment() {
        return segment;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public TieredExposureBundleStatus getStatus() {
        return status;
    }

    public void setStatus(TieredExposureBundleStatus status) {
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

    public boolean canMoveTo(TieredExposureBundleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(TieredExposureBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered exposure bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered exposure bundle", code);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public TieredExposureBundle copy() {
        return new TieredExposureBundle(code, name, channel, category, segment, costCenter, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
