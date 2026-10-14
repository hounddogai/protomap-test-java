package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.text.Text;

/** One standalone price window, with what the planners need to act on it. */
public final class StandalonePriceWindow {
    private String code;
    private String label;
    private final String currency;
    private String costCenter;
    private final double floorValue;
    private double margin;
    private int expiresAt;
    private final double budget;
    private final String phone;
    private final String description;
    private StandalonePriceWindowStatus status;

    public StandalonePriceWindow(
            String code,
            String label,
            String currency,
            String costCenter,
            double floorValue,
            double margin,
            int expiresAt,
            double budget,
            String phone,
            String description,
            StandalonePriceWindowStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.costCenter = costCenter;
        this.floorValue = floorValue;
        this.margin = margin;
        this.expiresAt = expiresAt;
        this.budget = budget;
        this.phone = phone;
        this.description = description;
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

    public String getCurrency() {
        return currency;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getBudget() {
        return budget;
    }

    public String getPhone() {
        return phone;
    }

    public String getDescription() {
        return description;
    }

    public StandalonePriceWindowStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePriceWindowStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StandalonePriceWindowStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == StandalonePriceWindowStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "standalone price window", code);
    }

    public double netValue() {
        return Math.round((floorValue - (double) expiresAt) * 100.0) / 100.0;
    }

    public StandalonePriceWindow copy() {
        return new StandalonePriceWindow(
                code,
                label,
                currency,
                costCenter,
                floorValue,
                margin,
                expiresAt,
                budget,
                phone,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
