package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.text.Text;

/** A seasonal validation digest. Its code is unique within a tenant. */
public final class SeasonalValidationDigest {
    private String code;
    private String name;
    private String ownerId;
    private final String region;
    private final double margin;
    private int quantity;
    private final double ratio;
    private SeasonalValidationDigestStatus status;

    public SeasonalValidationDigest(
            String code,
            String name,
            String ownerId,
            String region,
            double margin,
            int quantity,
            double ratio,
            SeasonalValidationDigestStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.region = region;
        this.margin = margin;
        this.quantity = quantity;
        this.ratio = ratio;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getRegion() {
        return region;
    }

    public double getMargin() {
        return margin;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getRatio() {
        return ratio;
    }

    public SeasonalValidationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalValidationDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalValidationDigestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == SeasonalValidationDigestStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalValidationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal validation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) quantity - ratio) * 100.0) / 100.0;
    }

    public SeasonalValidationDigest copy() {
        return new SeasonalValidationDigest(code, name, ownerId, region, margin, quantity, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
