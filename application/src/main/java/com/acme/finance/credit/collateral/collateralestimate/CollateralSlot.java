package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;

/** One collateral slot, with what the planners need to act on it. */
public final class CollateralSlot {
    private String code;
    private String label;
    private String category;
    private final int quantity;
    private int expiresAt;
    private String region;
    private final int tenorDays;
    private final String entityCode;
    private CollateralSlotStatus status;

    public CollateralSlot(
            String code,
            String label,
            String category,
            int quantity,
            int expiresAt,
            String region,
            int tenorDays,
            String entityCode,
            CollateralSlotStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.quantity = quantity;
        this.expiresAt = expiresAt;
        this.region = region;
        this.tenorDays = tenorDays;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public CollateralSlotStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralSlotStatus status) {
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

    public boolean canMoveTo(CollateralSlotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CollateralSlotStatus.READY || next == CollateralSlotStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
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
                return next == CollateralSlotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CollateralSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netVolume() {
        return Math.round(((double) tenorDays + (double) quantity) * 100.0) / 100.0;
    }

    public CollateralSlot copy() {
        return new CollateralSlot(code, label, category, quantity, expiresAt, region, tenorDays, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
