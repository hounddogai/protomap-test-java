package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.text.Text;

/** A deferral score. Its code is unique within a tenant. */
public final class DeferralScore {
    private final String code;
    private final String name;
    private final int valueDate;
    private int version;
    private final String locale;
    private final double floorValue;
    private final int sequence;
    private final String description;
    private final int graceDays;
    private final String region;
    private DeferralScoreStatus status;

    public DeferralScore(
            String code,
            String name,
            int valueDate,
            int version,
            String locale,
            double floorValue,
            int sequence,
            String description,
            int graceDays,
            String region,
            DeferralScoreStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.version = version;
        this.locale = locale;
        this.floorValue = floorValue;
        this.sequence = sequence;
        this.description = description;
        this.graceDays = graceDays;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLocale() {
        return locale;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getSequence() {
        return sequence;
    }

    public String getDescription() {
        return description;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getRegion() {
        return region;
    }

    public DeferralScoreStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralScoreStatus status) {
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

    public boolean canMoveTo(DeferralScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DeferralScoreStatus.SUSPENDED || next == DeferralScoreStatus.CLOSED;
            }
            case PENDING -> {
                return next == DeferralScoreStatus.ACTIVE || next == DeferralScoreStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == DeferralScoreStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == DeferralScoreStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DeferralScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "deferral score", code);
    }

    public double weightedVolume() {
        return Math.round(((double) valueDate - (double) graceDays) * 100.0) / 100.0;
    }

    public DeferralScore copy() {
        return new DeferralScore(
                code,
                name,
                valueDate,
                version,
                locale,
                floorValue,
                sequence,
                description,
                graceDays,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
