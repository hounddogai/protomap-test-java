package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.text.Text;

/** One lenient journal threshold, with what the planners need to act on it. */
public final class LenientJournalThreshold {
    private String code;
    private final String title;
    private final double cost;
    private String externalRef;
    private final String channel;
    private int updatedAt;
    private final String timezone;
    private final double floorValue;
    private final String costCenter;
    private final double weight;
    private LenientJournalThresholdStatus status;

    public LenientJournalThreshold(
            String code,
            String title,
            double cost,
            String externalRef,
            String channel,
            int updatedAt,
            String timezone,
            double floorValue,
            String costCenter,
            double weight,
            LenientJournalThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.externalRef = externalRef;
        this.channel = channel;
        this.updatedAt = updatedAt;
        this.timezone = timezone;
        this.floorValue = floorValue;
        this.costCenter = costCenter;
        this.weight = weight;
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

    public double getCost() {
        return cost;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getChannel() {
        return channel;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getWeight() {
        return weight;
    }

    public LenientJournalThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LenientJournalThresholdStatus status) {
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

    public boolean canMoveTo(LenientJournalThresholdStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientJournalThresholdStatus.FAILED;
            }
            case QUEUED -> {
                return next == LenientJournalThresholdStatus.RUNNING || next == LenientJournalThresholdStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LenientJournalThresholdStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientJournalThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient journal threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "lenient journal threshold", code);
    }

    public double adjustedLoad() {
        return Math.round((cost + weight) * 100.0) / 100.0;
    }

    public LenientJournalThreshold copy() {
        return new LenientJournalThreshold(
                code,
                title,
                cost,
                externalRef,
                channel,
                updatedAt,
                timezone,
                floorValue,
                costCenter,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
