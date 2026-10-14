package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.kit.text.Text;

/** A capped standalone price claim. Its code is unique within a tenant. */
public final class CappedStandalonePriceClaim {
    private final String code;
    private String name;
    private int startsAt;
    private final String summary;
    private String timezone;
    private double discount;
    private final String entityCode;
    private final boolean pinned;
    private CappedStandalonePriceClaimStatus status;

    public CappedStandalonePriceClaim(
            String code,
            String name,
            int startsAt,
            String summary,
            String timezone,
            double discount,
            String entityCode,
            boolean pinned,
            CappedStandalonePriceClaimStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.summary = summary;
        this.timezone = timezone;
        this.discount = discount;
        this.entityCode = entityCode;
        this.pinned = pinned;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getSummary() {
        return summary;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isPinned() {
        return pinned;
    }

    public CappedStandalonePriceClaimStatus getStatus() {
        return status;
    }

    public void setStatus(CappedStandalonePriceClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedStandalonePriceClaimStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedStandalonePriceClaimStatus.IN_REVIEW || next == CappedStandalonePriceClaimStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == CappedStandalonePriceClaimStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == CappedStandalonePriceClaimStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CappedStandalonePriceClaimStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedStandalonePriceClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped standalone price claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((double) startsAt * discount * 100.0) / 100.0;
    }

    public CappedStandalonePriceClaim copy() {
        return new CappedStandalonePriceClaim(
                code,
                name,
                startsAt,
                summary,
                timezone,
                discount,
                entityCode,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
